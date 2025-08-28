package site.viosmash.dal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import site.viosmash.dal.dataobject.UserRole;

import java.util.List;

public interface UserRoleRepository extends JpaRepository<UserRole, Long> {
    List<UserRole> findAllByUserId(Long userId);
}
