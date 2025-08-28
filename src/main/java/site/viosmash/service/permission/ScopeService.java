package site.viosmash.service.permission;

import org.springframework.data.domain.Page;
import site.viosmash.controller.permission.vo.ScopeReqVO;
import site.viosmash.dal.dataobject.Scope;
import site.viosmash.pojo.PageResult;

public interface ScopeService {
    Scope createScope(ScopeReqVO req);
    Scope updateScope(Long id, ScopeReqVO req);
    PageResult<Scope> getPageScope(int page, int limit);

}
