package site.viosmash.service.permission;

import site.viosmash.controller.permission.vo.ResourceBasedRoleCreateReqVO;
import site.viosmash.dal.dataobject.ResourceBasedRole;
import site.viosmash.pojo.PageResult;

public interface ResourceBasedRoleService {
    ResourceBasedRole createResourceBasedRole(ResourceBasedRoleCreateReqVO req);
    void delete(Long resourceBasedRoleId);
    PageResult<ResourceBasedRole> getPageResourceBasedRole(String type, Long typeId, int page, int limit);
}
