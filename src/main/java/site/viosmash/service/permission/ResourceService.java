package site.viosmash.service.permission;

import site.viosmash.controller.permission.vo.ResourceCreateReqVO;
import site.viosmash.dal.dataobject.Resource;
import site.viosmash.pojo.PageResult;

public interface ResourceService {
    Resource createResource(ResourceCreateReqVO req);
    PageResult<Resource> getPageResource(int page, int limit);
    void delete(Long resourceId);
}
