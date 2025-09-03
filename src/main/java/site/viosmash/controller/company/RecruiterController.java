package site.viosmash.controller.company;

import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.company.vo.RecruiterReqVO;
import site.viosmash.controller.company.vo.RecruiterRespVO;
import site.viosmash.dal.dataobject.Recruiter;
import site.viosmash.pojo.CommonResult;
import site.viosmash.pojo.PageResult;
import site.viosmash.service.company.RecruiterService;

@RestController
@RequiredArgsConstructor
@RequestMapping(ApiPath.RECRUITER)
@Tag(name = "Recruiter", description = "endpoint for managing recruiter")
public class RecruiterController {
    private final RecruiterService recruiterService;

    @PostMapping
    @PreAuthorize("@ss.hasResource('recruiter')")
    public CommonResult<RecruiterRespVO> saveRecruiter(
            @Valid @RequestBody RecruiterReqVO req) {
        Recruiter recruiter = recruiterService.createRecruiter(req);
        RecruiterRespVO resp = new RecruiterRespVO();

        BeanUtils.copyProperties(recruiter, resp);

        return CommonResult.success(resp);
    }


    @GetMapping("/page")
    @PreAuthorize("@ss.hasResource('recruiter')")
    public CommonResult<PageResult> getPageRecruiter(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "10") int limit
    ) {
        return null;
    }
}
