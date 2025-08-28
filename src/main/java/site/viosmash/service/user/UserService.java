package site.viosmash.service.user;

import site.viosmash.controller.user.vo.UserCreateReqVO;
import site.viosmash.dal.dataobject.User;

public interface UserService {
    User createUser(UserCreateReqVO req);
}
