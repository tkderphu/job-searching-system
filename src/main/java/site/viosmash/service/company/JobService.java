package site.viosmash.service.company;

import site.viosmash.controller.company.vo.JobReqVO;
import site.viosmash.dal.dataobject.Job;
import site.viosmash.pojo.PageResult;

public interface JobService {

    Job saveJob(JobReqVO req);

    PageResult<Job> getPage(Long companyId, String keyword, String position,
                            String workingForm, Float startRange, Float endRange,
                            String address, Float startEx, Float endEx,
                            int page, int limit, String sort, String sortType);
//    PageResult<Job> getPage()

}
