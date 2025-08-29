package site.viosmash.controller.company.vo;

import lombok.Data;
import site.viosmash.controller.user.vo.UserCreateReqVO;
import site.viosmash.dal.dataobject.Recruiter;

@Data
public class RecruiterReqVO extends UserCreateReqVO {
    private Recruiter.Position position;
    private Long companyId;
}
