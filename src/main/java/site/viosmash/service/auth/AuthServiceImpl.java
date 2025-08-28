package site.viosmash.service.auth;

import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import site.viosmash.constants.JwtClaims;
import site.viosmash.controller.auth.vo.AuthRespVO;
import site.viosmash.dal.dataobject.*;
import site.viosmash.dal.repository.*;
import site.viosmash.exception.ServiceException;
import site.viosmash.jwt.JwtProperties;
import site.viosmash.jwt.JwtService;
import site.viosmash.pojo.KeyPair;
import site.viosmash.security.Authorization;
import site.viosmash.service.permission.PermissionService;
import site.viosmash.service.permission.UserRoleService;
import site.viosmash.utils.CollUtils;
import site.viosmash.utils.MapUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{

    private final UserRepository userRepository;
    private final UserSessionRepository userSessionRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final PermissionRepository permissionRepository;
    private final UserRoleRepository userRoleRepository;
    private final ResourceBasedRoleRepository resourceBasedRoleRepository;
    @Resource
    private JwtProperties jwtProperties;

    @Override
    public AuthRespVO login(String username, String password) {
        User user = userRepository
                .findByUsername(username)
                .orElseThrow(() -> new ServiceException("Username not found", 404));

        if(passwordEncoder.matches(password, user.getPassword())) {
            throw new ServiceException("Password don't match", 404);
        }

        String refreshToken = buildRefreshToken(user);
        String accessToken = buildAccessToken(user, refreshToken);
        /**
         * Store accessTokenId into redis(not implement yet)(black list)
         */

        String refreshTokenId = (String)jwtService.extractClaim(JwtClaims.ID_TOKEN, refreshToken);

        UserSession session = new UserSession()
                .setUser(user)
                .setLoggedInAt(LocalDateTime.now())
                .setRevoked(false)
                .setRefreshTokenId(refreshTokenId);

        this.userSessionRepository.save(session);

        return new AuthRespVO(accessToken, refreshToken);
    }

    private String buildRefreshToken(User user) {
        String idToken = UUID.randomUUID().toString();
        Map<String, Object> claimsProperties = new HashMap<>();
        claimsProperties.put(JwtClaims.ID_TOKEN, idToken);
        claimsProperties.put(JwtClaims.EXPIRED, System.currentTimeMillis() + jwtProperties.getRefreshToken());
        claimsProperties.put(JwtClaims.SUB, user.getId());
        String jwt = this.jwtService.generateToken(claimsProperties);
        return jwt;
    }

    private String buildAccessToken(User user, String refreshToken) {

        /**
         * Permission of user
         */
        List<Permission> permissions = permissionRepository
                .findAllByUserId(user.getId());

        /**
         * Role of user
         */
        List<Role> roles = CollUtils.convertList(
                userRoleRepository.findAllByUserId(user.getId()),
                UserRole::getRole
        );

        List<ResourceBasedRole> resourceBasedRoles = resourceBasedRoleRepository
                .findAllByRoles(CollUtils.convertList(roles, Role::getId));

        String idToken = UUID.randomUUID().toString();

        Authorization authorization = new Authorization(
                MapUtils.convertMap(CollUtils.convertSet(resourceBasedRoles, resourceBasedRole -> {
                    return new KeyPair(resourceBasedRole.getRole().getName(), resourceBasedRole.getResource().getName());
                })),
                MapUtils.convertMap(CollUtils.convertSet(permissions, permission -> {
                    return new KeyPair(permission.getResource().getName(), permission.getScope().getName());
                }))
        );

        Map<String, Object> claimsProperties = new HashMap<>();
        claimsProperties.put(JwtClaims.ID_TOKEN, idToken);
        claimsProperties.put(JwtClaims.EMAIL, user.getEmail());
        claimsProperties.put(JwtClaims.EXPIRED, System.currentTimeMillis() + jwtProperties.getAccessToken());
        claimsProperties.put(JwtClaims.SUB, user.getId());
        claimsProperties.put(JwtClaims.FIRST_NAME, user.getFirstName());
        claimsProperties.put(JwtClaims.LAST_NAME, user.getLastName());
        claimsProperties.put(JwtClaims.PREFERRED_NAME, user.getUsername());
        claimsProperties.put(JwtClaims.AUTHORIZATION, authorization);
        claimsProperties.put(JwtClaims.REFRESH_TOKEN, refreshToken);
        claimsProperties.put(JwtClaims.ROLES, CollUtils.convertSet(roles, role -> {
            return new site.viosmash.security.Role(role.getName(), role.getRoleType());
        }));

        String jwt = this.jwtService.generateToken(claimsProperties);
        return jwt;
    }

    @Override
    public AuthRespVO refreshAccessToken(String refreshToken) {
        ServiceException unauthorizedException = new ServiceException("Unauthorized", 401);

        if(System.currentTimeMillis() > (Long)jwtService.extractClaim(JwtClaims.EXPIRED, refreshToken)) {
            throw unauthorizedException;
        }

        String refreshTokenId = (String)jwtService.extractClaim(JwtClaims.ID_TOKEN, refreshToken);

        UserSession session = userSessionRepository.findByRefreshTokenId(refreshTokenId)
                .orElseThrow(() -> unauthorizedException);

        if(session.getRevoked()) {
            throw unauthorizedException;
        }

        String accessToken = buildAccessToken(session.getUser(), refreshToken);

        return new AuthRespVO(accessToken, refreshToken);
    }

    @Override
    @Transactional(rollbackFor = ServiceException.class)
    public void logout(String accessToken) {

        /**
         * using blacklist to restrict access token(not implemented yet)
         */
        String refreshToken = (String)jwtService.extractClaim(JwtClaims.REFRESH_TOKEN, accessToken);
        String refreshTokenId = (String)jwtService.extractClaim(JwtClaims.ID_TOKEN, refreshToken);
        userSessionRepository.updateRevokedByRefreshTokenId(refreshTokenId, true);
    }
}
