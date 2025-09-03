package site.viosmash.controller.company;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.company.vo.ApplicationCreateReqVO;
import site.viosmash.controller.company.vo.ApplicationRespVO;
import site.viosmash.dal.dataobject.Application;
import site.viosmash.pojo.CommonResult;
import site.viosmash.pojo.PageResult;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@RestController
@RequiredArgsConstructor
@RequestMapping(ApiPath.APPLICATION)
public class ApplicationController {


    @Operation(summary = "apply job")
    @PostMapping(consumes = {"multipart/form-data"})
    public CommonResult<Long> apply(
            @RequestPart("cv")MultipartFile cvFile,
            @RequestPart("req")ApplicationCreateReqVO req) {
        req.setUserId(1l);
        return null;
    }

    @GetMapping("/{type}/{typeId}")
    @Operation(summary = "get page application by job/user")
    @Parameter(name = "type", description = "type = user/job", required = true)
    @Parameter(name = "typeId", description = "id of user/job", required = true)
    @Parameter(name = "sort", description = "sort by: createdAt")
    @Parameter(name = "sortType", description = "asc/desc")
    @Parameter(name = "status", description = "status of application")
    public CommonResult<PageResult<ApplicationRespVO>> getPageApplicationBy(
            @PathVariable("typeId") Long typeId,
            @PathVariable("type") String type,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "10") int limit,
            @RequestParam(value = "sort", required = false, defaultValue = "createdAt") String sort,
            @RequestParam(value = "sortType", required = false) String sortType,
            @RequestParam(value = "status", required = false) Application.ApplicationStatus status) {
        return null;
    }

    @Operation(summary = "update status of application")
    @PutMapping("/{id}")
    @Parameter(name = "id", description = "id of application", required = true)
    public CommonResult<Boolean> updateJobStatus(
            @PathVariable("id") Long applicationId,
            @RequestBody Application.ApplicationStatus status) {
        return null;
    }


}
