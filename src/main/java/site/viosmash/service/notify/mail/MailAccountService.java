package site.viosmash.service.notify.mail;

import site.viosmash.dal.dataobject.notify.mail.MailAccount;
import site.viosmash.pojo.PageResult;

import java.util.Set;

public interface MailAccountService {
    Long save();
    PageResult<MailAccount> getPage(Long userId, int page, int limit);
    void delete(Long mailAccountId);

    void addShareUsers(Long mailAccountId, Set<Long> userIds);
    void removeShareUsers(Long mailAccountId, Set<Long> userIds);
}
