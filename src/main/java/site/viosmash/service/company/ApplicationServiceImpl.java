package site.viosmash.service.company;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import site.viosmash.controller.company.vo.ApplicationCreateReqVO;

/**
 * @author Nguyen Quang Phu
 * @since 04/09/2025
 */
@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService{
    @Override
    public Long apply(Long userId, ApplicationCreateReqVO req) {
        return 0L;
    }
}
