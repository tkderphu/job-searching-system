package site.viosmash.dal.repository.notify.mail;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import site.viosmash.dal.dataobject.notify.mail.MailAccount;

import java.util.List;

/**
 * @author Nguyen Quang Phu
 * @since 04/09/2025
 */
public interface MailAccountRepository extends JpaRepository<MailAccount, Long> {
    @Query(value = "SELECT * FROM mail_accounts WHERE user_id = :userId AND share_among_users @> cast(:sharedUserIdJson AS jsonb)", nativeQuery = true)
    List<MailAccount> findByUserIdAndSharedUserIdInJson(
            @Param("userId") Long userId,
            @Param("sharedUserIdJson") String sharedUserIdJson
    );
}
