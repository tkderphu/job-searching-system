package site.viosmash.dal.repository.notify.mail;

import org.springframework.data.jpa.repository.JpaRepository;
import site.viosmash.dal.dataobject.notify.mail.MailMessage;

/**
 * @author Nguyen Quang Phu
 * @since 04/09/2025
 */
public interface MailMessageRepository extends JpaRepository<MailMessage, Long> {
}
