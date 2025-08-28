package site.viosmash.dal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import site.viosmash.dal.dataobject.ResourceBasedRole;

import java.util.Collection;
import java.util.List;

public interface ResourceBasedRoleRepository extends JpaRepository<ResourceBasedRole, Long> {

    @Query("SELECT rb FROM ResourceBasedRole rb WHERE rb.role.id IN (:roleIds)")
    List<ResourceBasedRole> findAllByRoles(Collection<Long> roleIds);
}
