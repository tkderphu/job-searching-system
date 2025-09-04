package site.viosmash.service.notify.mail;

import site.viosmash.dal.dataobject.notify.mail.MailTemplate;
import site.viosmash.pojo.PageResult;

import java.util.Set;

public interface MailTemplateService {
    Long save();
    PageResult<MailTemplate> getPage(Long userId, int page, int limit);
    void delete(Long mailTemplateId);


    void addShareUsers(Long mailAccountId, Set<Long> userIds);
    void removeShareUsers(Long mailAccountId, Set<Long> userIds);
}
