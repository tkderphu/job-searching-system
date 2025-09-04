package site.viosmash.dal.repository.notify.mail;

import org.springframework.data.jpa.repository.JpaRepository;
import site.viosmash.dal.dataobject.notify.mail.MailTemplate;

public interface MailTemplateRepository extends JpaRepository<MailTemplate, Long> {
}
