package site.viosmash.service.permission;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import site.viosmash.controller.permission.vo.ResourceBasedRoleCreateReqVO;
import site.viosmash.dal.dataobject.Resource;
import site.viosmash.dal.dataobject.ResourceBasedRole;
import site.viosmash.dal.dataobject.Role;
import site.viosmash.dal.repository.ResourceBasedRoleRepository;
import site.viosmash.dal.repository.ResourceRepository;
import site.viosmash.dal.repository.RoleRepository;
import site.viosmash.exception.ServiceException;
import site.viosmash.pojo.PageResult;

@RequiredArgsConstructor
@Service
public class ResourceBasedRoleServiceImpl implements ResourceBasedRoleService{

    private final ResourceBasedRoleRepository resourceBasedRoleRepository;
    private final ResourceRepository resourceRepository;
    private final RoleRepository roleRepository;

    @Override
    public ResourceBasedRole createResourceBasedRole(ResourceBasedRoleCreateReqVO req) {
        Resource resource = resourceRepository.findById(req.getResourceId())
                .orElseThrow(() -> new ServiceException("not found resource", 404));

        Role role = roleRepository.findById(req.getRoleId())
                .orElseThrow(() -> new ServiceException("not found role", 404));

        ResourceBasedRole resourceBasedRole = new ResourceBasedRole();
        resourceBasedRole.setResource(resource);
        resourceBasedRole.setRole(role);


        this.resourceBasedRoleRepository.save(resourceBasedRole);

        return resourceBasedRole;
    }


    @Override
    public void delete(Long resourceBasedRoleId) {
        this.roleRepository.deleteById(resourceBasedRoleId);
    }

    @Override
    public PageResult<ResourceBasedRole> getPageResourceBasedRole(String type, Long typeId, int page, int limit) {
        PageRequest pageable = PageRequest.of(page - 1, limit);
        Page<ResourceBasedRole> rolePage;
        if(type == null || type.isEmpty()) {
            rolePage =  this.resourceBasedRoleRepository.findAll(pageable);
        } else {
            if(type.equals("role")) {
                rolePage =  this.resourceBasedRoleRepository.findAllByRoleId(typeId,pageable);
            } else {
                rolePage =  this.resourceBasedRoleRepository.findAllByResourceId(typeId,pageable);
            }
        }
        return new PageResult<>(page, limit, rolePage.getTotalPages(), rolePage.getContent());
    }
}
