package site.viosmash.jwt;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import site.viosmash.constants.JwtClaims;
import site.viosmash.security.Authorization;
import site.viosmash.security.Role;
import site.viosmash.security.SecurityUtils;
import site.viosmash.security.UserSessionContext;

import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String token = SecurityUtils.obtainToken(request);
        if(token == null)  {
            filterChain.doFilter(request, response);
            return;
        }
        Long tokenExpiredAt = (Long) jwtService.extractClaim(JwtClaims.EXPIRED, token);

        if(System.currentTimeMillis() <= tokenExpiredAt) {

            UserSessionContext userSessionContext = new UserSessionContext()
                    .setId((Long)jwtService.extractClaim(JwtClaims.SUB, token))
                    .setUsername((String)jwtService.extractClaim(JwtClaims.PREFERRED_NAME, token))
                    .setRoles((Set<Role>)jwtService.extractClaim(JwtClaims.ROLES, token))
                    .setAuthorization((Authorization) jwtService.extractClaim(JwtClaims.AUTHORIZATION, token));

            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                    userSessionContext, null, Collections.emptyList()
            );

            authentication.setDetails(new WebAuthenticationDetails(request));
        }
        filterChain.doFilter(request, response);
    }
}
