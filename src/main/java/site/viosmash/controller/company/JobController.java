package site.viosmash.controller.company;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.company.vo.JobReqVO;
import site.viosmash.dal.dataobject.Job;
import site.viosmash.pojo.CommonResult;
import site.viosmash.service.company.JobService;

@RequiredArgsConstructor
@RequestMapping(ApiPath.JOB)
@RestController
@Tag(name = "Job", description = "endpoint for managing job")
public class JobController {

    private final JobService jobService;

    @PostMapping
    @Operation(summary = "create new job")
    public CommonResult<Long> createJob(@RequestBody JobReqVO jobReq) {
        Job job = jobService.saveJob(jobReq);
        return CommonResult.success(job.getId());
    }

}
