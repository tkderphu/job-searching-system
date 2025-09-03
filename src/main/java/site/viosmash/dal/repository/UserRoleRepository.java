package site.viosmash.dal.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import site.viosmash.dal.dataobject.UserRole;

import java.util.List;

public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
    List<UserRole> findAllByUserId(Long userId);

    Page<UserRole> findAllByUserId(Long userId, Pageable pageable);

    Page<UserRole> findAllByRoleId(Long roleId, Pageable pageable);
}
