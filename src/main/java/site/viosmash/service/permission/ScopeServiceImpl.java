package site.viosmash.service.permission;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import site.viosmash.controller.permission.vo.ScopeReqVO;
import site.viosmash.dal.dataobject.Scope;
import site.viosmash.dal.repository.ScopeRepository;
import site.viosmash.exception.ServiceException;
import site.viosmash.pojo.PageResult;

@Service
@RequiredArgsConstructor
public class ScopeServiceImpl implements ScopeService{
    private final ScopeRepository scopeRepository;
    @Override
    public Scope createScope(ScopeReqVO req) {
        Scope scope = new Scope();
        scope.setName(req.getName());
        scope.setDescription(req.getDescription());
        this.scopeRepository.save(scope);
        return scope;
    }

    @Override
    public Scope updateScope(Long id, ScopeReqVO req) {
        Scope scope = this.scopeRepository.findById(id)
                .orElseThrow(() -> new ServiceException("not found scope", 404));
        scope.setName(req.getName());
        this.scopeRepository.save(scope);
        return scope;
    }

    @Override
    public PageResult<Scope> getPageScope(int page, int limit) {
        Page<Scope> pageScope = this.scopeRepository.findAll(PageRequest.of(page - 1, limit));
        return new PageResult<>(
                page, limit, pageScope.getTotalPages(),
                pageScope.getContent()
        );
    }
}
