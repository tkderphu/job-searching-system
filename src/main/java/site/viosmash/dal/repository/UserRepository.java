package site.viosmash.dal.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import site.viosmash.dal.dataobject.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    Optional<User> findByEmail(String email);

    @Query("""
            select u from User u WHERE CONCAT(u.firstName, ' ', u.lastName) like CONCAT('%',:keyword,'%')
            """)
    Page<User> findByKeyword(String keyword, Pageable pageable);
}
