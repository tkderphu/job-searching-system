package site.viosmash.service.permission;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import site.viosmash.constants.RoleTypeEnum;
import site.viosmash.controller.permission.vo.RoleCreateReqVO;
import site.viosmash.dal.dataobject.Role;
import site.viosmash.dal.repository.RoleRepository;
import site.viosmash.pojo.PageResult;

@Service
@RequiredArgsConstructor
public class RoleServiceImpl implements RoleService{
    private final RoleRepository roleRepository;
    @Override
    public Role createRole(RoleCreateReqVO req) {
        Role role = new Role();
        role.setRoleType(req.getRoleType());
        role.setName(req.getName());
        this.roleRepository.save(role);
        return role;
    }

    @Override
    public PageResult<Role> getPageRole(int page,int limit, RoleTypeEnum roleType) {
        Pageable pageable = PageRequest.of(page - 1, limit);
        Page<Role> rolePage;
        if(roleType != null) {
            rolePage = roleRepository.findAllByRoleType(roleType, pageable);
        } else {
            rolePage = roleRepository.findAll(pageable);
        }

        return new PageResult<>(page, limit, rolePage.getTotalPages(), rolePage.getContent());
    }

    @Override
    public void deleteRole(Long roleId) {
        throw new UnsupportedOperationException("not implemented yet");
    }
}
