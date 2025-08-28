package site.viosmash.service.permission;

import site.viosmash.controller.permission.vo.UserRoleReqVO;
import site.viosmash.dal.dataobject.UserRole;
import site.viosmash.pojo.PageResult;

public interface UserRoleService {
    UserRole createUserRole(UserRoleReqVO req);
    UserRole updateUserRole(Long userRoleId, UserRoleReqVO req);
    void deleteUserRole(Long userRoleId);
    PageResult<UserRole> getPageUserRole(int page, int limit);
    PageResult<UserRole> getPageUserRoleByUser(int page, int limit, Long userId);
    PageResult<UserRole> getPageUserRoleByRole(int page, int limit, Long roleId);
}
