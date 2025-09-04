package site.viosmash.service.company;

import site.viosmash.controller.company.vo.ApplicationCreateReqVO;

public interface ApplicationService {
    Long apply(Long userId, ApplicationCreateReqVO req);
}
