package site.viosmash.service.permission;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import site.viosmash.controller.permission.vo.PermissionCreateReqVO;
import site.viosmash.dal.dataobject.Permission;
import site.viosmash.dal.dataobject.Resource;
import site.viosmash.dal.dataobject.Scope;
import site.viosmash.dal.dataobject.User;
import site.viosmash.dal.repository.PermissionRepository;
import site.viosmash.dal.repository.ResourceRepository;
import site.viosmash.dal.repository.ScopeRepository;
import site.viosmash.dal.repository.UserRepository;
import site.viosmash.exception.ServiceException;
import site.viosmash.pojo.PageResult;

@Service
@RequiredArgsConstructor
public class PermissionServiceImpl implements PermissionService{
    private final PermissionRepository permissionRepository;
    private final UserRepository userRepository;
    private final ResourceRepository resourceRepository;
    private final ScopeRepository scopeRepository;

    @Override
    public Permission createPermission(PermissionCreateReqVO req) {

        User user = userRepository.findById(req.getUserId())
                .orElseThrow(() -> new ServiceException("not found user", 404));

        Resource resource = resourceRepository.findById(req.getResourceId())
                .orElseThrow(() -> new ServiceException("not found resource", 404));

        Scope scope = scopeRepository.findById(req.getScopeId())
                .orElseThrow(() -> new ServiceException("not found scope", 404));

        Permission permission = new Permission();
        permission.setResource(resource);
        permission.setScope(scope);
        permission.setUser(user);

        this.permissionRepository.save(permission);

        return permission;
    }

    @Override
    public void delete(Long permissionId) {
        this.permissionRepository.deleteById(permissionId);
    }

    @Override
    public PageResult<Permission> getPagePermission(int page, int limit) {
        Page<Permission> permissionPage = this.permissionRepository.findAll(PageRequest.of(page - 1, limit));
        return new PageResult<>(page, limit, permissionPage.getTotalPages(), permissionPage.getContent());
    }
}
