package site.viosmash.dal.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import site.viosmash.constants.RoleTypeEnum;
import site.viosmash.dal.dataobject.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Page<Role> findAllByRoleType(RoleTypeEnum roleType, Pageable pageable);
}
