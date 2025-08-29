package site.viosmash.service.company;

import org.springframework.data.domain.Page;
import site.viosmash.controller.company.vo.JobReqVO;
import site.viosmash.dal.dataobject.Job;
import site.viosmash.pojo.PageResult;

public interface JobService {

    Job saveJob(JobReqVO req);
//    PageResult<Job> getPage()

}
