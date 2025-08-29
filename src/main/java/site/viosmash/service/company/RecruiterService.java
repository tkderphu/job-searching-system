package site.viosmash.service.company;

import site.viosmash.controller.company.vo.RecruiterReqVO;
import site.viosmash.dal.dataobject.Recruiter;
import site.viosmash.pojo.PageResult;

public interface RecruiterService {
    Recruiter createRecruiter(RecruiterReqVO req);
    PageResult<Recruiter> getPage(Long companyId, int page, int limit);
}
