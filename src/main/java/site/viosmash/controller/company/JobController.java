package site.viosmash.controller.company;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.web.bind.annotation.*;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.company.vo.JobReqVO;
import site.viosmash.controller.company.vo.JobRespVO;
import site.viosmash.dal.dataobject.Job;
import site.viosmash.pojo.CommonResult;
import site.viosmash.pojo.PageResult;
import site.viosmash.service.company.JobService;
import site.viosmash.utils.CollUtils;
import site.viosmash.utils.ObjectUtils;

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


    @GetMapping("/page")
    @Operation(summary = "get page jobs")
    public CommonResult<PageResult<JobRespVO>> getPage(
            @Parameter(description = "company id")
            @RequestParam(value = "companyId", required = false) Long companyId,

            @Parameter(description = "name or description")
            @RequestParam(value = "keyword", required = false) String keyword,

            @Parameter(description = "position")
            @RequestParam(value = "position", required = false) String position,

            @Parameter(description = "working form: [PART_TIME, FULL_TIME]")
            @RequestParam(value = "workingForm", required = false) String workingForm,

            @Parameter(description = "start salary range")
            @RequestParam(value = "startRange", required = false) Float startRange,

            @Parameter(description = "end salary range")
            @RequestParam(value = "endRange", required = false) Float endRange,

            @Parameter(description = "working place")
            @RequestParam(value = "address", required = false) String address,

            @Parameter(description = "start range experience")
            @RequestParam(value = "startEx", required = false) Float startEx,

            @Parameter(description = "end range experience")
            @RequestParam(value = "endEx", required = false) Float endEx,


            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "15") int limit,

            @Parameter(description = "sort properties: [createdAt, salary, experience]")
            @RequestParam(value = "sort", required = false) String sort,

            @Parameter(description = "sort type: [asc, desc]")
            @RequestParam(value = "sortType", required = false) String sortType
    ) {
        PageResult<Job> pageResult = jobService.getPage(
                companyId, keyword, position, workingForm, startRange, endRange,
                address, startEx, endEx, page, limit, sort, sortType
        );

        return CommonResult.success(new PageResult<>(
                page, limit, pageResult.getTotalPages(),
                CollUtils.convertList(pageResult.getList(), r -> {
                    return ObjectUtils.copy(r, JobRespVO.class);
                })
        ));
    }
}
