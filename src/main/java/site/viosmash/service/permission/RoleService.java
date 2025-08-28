package site.viosmash.service.permission;

import site.viosmash.constants.RoleTypeEnum;
import site.viosmash.controller.permission.vo.RoleCreateReqVO;
import site.viosmash.dal.dataobject.Role;
import site.viosmash.pojo.PageResult;

public interface RoleService {
    Role createRole(RoleCreateReqVO req);
    PageResult<Role> getPageRole(int limit, int page, RoleTypeEnum roleType);
    void deleteRole(Long roleId);
}
