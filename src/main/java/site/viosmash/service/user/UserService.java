package site.viosmash.service.user;

import site.viosmash.controller.user.vo.UserCreateReqVO;
import site.viosmash.dal.dataobject.User;
import site.viosmash.pojo.PageResult;

public interface UserService {
    User createUser(UserCreateReqVO req);

    PageResult<User> getPageUser(String keyword, int page, int limit);
}
