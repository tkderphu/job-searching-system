package site.viosmash.dal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import site.viosmash.dal.dataobject.UserSession;

import java.util.Optional;

public interface UserSessionRepository extends JpaRepository<UserSession, Long> {
    Optional<UserSession> findByRefreshTokenId(String refreshTokenId);

    @Modifying
    @Query("UPDATE UserSession u SET u.revoked = :revoked WHERE u.refreshTokenId = :refreshTokenId")
    int updateRevokedByRefreshTokenId(String refreshTokenId, boolean revoked);
}
