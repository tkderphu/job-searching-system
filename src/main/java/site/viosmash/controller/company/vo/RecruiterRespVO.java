package site.viosmash.controller.company.vo;

import lombok.Data;
import site.viosmash.controller.user.vo.UserSimpleRespVO;
import site.viosmash.dal.dataobject.Recruiter;

@Data
public class RecruiterRespVO extends UserSimpleRespVO {
    private CompanyRespVO company;
    private Recruiter.Position position;
}
