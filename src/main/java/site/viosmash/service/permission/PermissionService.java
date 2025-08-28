package site.viosmash.service.permission;

import org.springframework.data.domain.Page;
import site.viosmash.controller.permission.vo.PermissionCreateReqVO;
import site.viosmash.dal.dataobject.Permission;
import site.viosmash.pojo.PageResult;

import java.util.List;

public interface PermissionService {
    Permission createPermission(PermissionCreateReqVO req);
    void delete(Long permissionId);


    PageResult<Permission> getPagePermission(int page, int limit);
}
