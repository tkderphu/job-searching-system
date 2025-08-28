package site.viosmash.service.permission;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import site.viosmash.controller.permission.vo.UserRoleReqVO;
import site.viosmash.dal.dataobject.Role;
import site.viosmash.dal.dataobject.User;
import site.viosmash.dal.dataobject.UserRole;
import site.viosmash.dal.repository.RoleRepository;
import site.viosmash.dal.repository.UserRepository;
import site.viosmash.dal.repository.UserRoleRepository;
import site.viosmash.exception.ServiceException;
import site.viosmash.pojo.PageResult;

@Service
@RequiredArgsConstructor
public class UserRoleServiceImpl implements UserRoleService{

    private final UserRoleRepository userRoleRepository;
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    @Override
    public UserRole createUserRole(UserRoleReqVO req) {

        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new ServiceException("not found user", 404));

        Role role = roleRepository.findById(req.getRoleId())
                .orElseThrow(() -> new ServiceException("not found role", 404));

        UserRole userRole = new UserRole();
        userRole.setRole(role);
        userRole.setUser(user);

        this.userRoleRepository.save(userRole);

        return userRole;
    }

    @Override
    public UserRole updateUserRole(Long userRoleId, UserRoleReqVO req) {
        return null;
    }

    @Override
    public void deleteUserRole(Long userRoleId) {

    }

    @Override
    public PageResult<UserRole> getPageUserRole(int page, int limit) {
        Page<UserRole> userRolePage = this.userRoleRepository.findAll(PageRequest.of(page - 1, limit));
        return new PageResult<>(page, limit, userRolePage.getTotalPages(), userRolePage.getContent());
    }

    @Override
    public PageResult<UserRole> getPageUserRoleByUser(int page, int limit, Long userId) {
        return null;
    }

    @Override
    public PageResult<UserRole> getPageUserRoleByRole(int page, int limit, Long roleId) {
        return null;
    }
}
