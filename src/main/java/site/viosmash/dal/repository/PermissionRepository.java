package site.viosmash.dal.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import site.viosmash.dal.dataobject.Permission;

import java.util.List;

public interface PermissionRepository extends JpaRepository<Permission, Long> {
    List<Permission> findAllByUserId(Long userId);
//    Page<Permission> findAll(String type, PageA)
}
