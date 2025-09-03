package site.viosmash.controller.company.vo;

import lombok.Data;
import site.viosmash.controller.user.vo.UserSimpleRespVO;
import site.viosmash.dal.dataobject.Application;

import java.time.LocalDateTime;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@Data
public class ApplicationRespVO {
    private Long id;
    private JobRespVO job;
    private UserSimpleRespVO user;
    private LocalDateTime createdAt;
    private LocalDateTime modifiedAt;
    private Application.ApplicationStatus status;
    private String cvUrl;
}
