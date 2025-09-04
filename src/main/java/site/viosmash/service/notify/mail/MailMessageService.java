package site.viosmash.service.notify.mail;

import site.viosmash.dal.dataobject.notify.mail.MailMessage;
import site.viosmash.pojo.PageResult;

/**
 * @author Nguyen Quang Phu
 * @since 04/09/2025
 */
public interface MailMessageService {
    Long save(String title, String fromMail, String toMail, String content);
    PageResult<MailMessage> getPage(int page, int limit);
}
