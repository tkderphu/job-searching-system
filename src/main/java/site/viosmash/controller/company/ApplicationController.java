package site.viosmash.controller.company;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.company.vo.ApplicationCreateReqVO;
import site.viosmash.controller.company.vo.ApplicationRespVO;
import site.viosmash.dal.dataobject.Application;
import site.viosmash.exception.ServiceException;
import site.viosmash.pojo.CommonResult;
import site.viosmash.pojo.PageResult;
import site.viosmash.service.company.ApplicationService;
import site.viosmash.third.google.GoogleDriveService;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@RestController
@RequiredArgsConstructor
@RequestMapping(ApiPath.APPLICATION)
@Tag(name = "Application(cv)", description = "endpoint for managing cv from seekers")
public class ApplicationController {

    private final GoogleDriveService googleDriveService;
    private final ApplicationService applicationService;

    @Operation(summary = "apply job")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public CommonResult<Long> apply(
            @Parameter(description = "CV file", required = true, content = @Content(mediaType = MediaType.APPLICATION_OCTET_STREAM_VALUE, schema = @Schema(type = "string", format = "binary")))
            @RequestPart(value = "cv", required = false)MultipartFile cvFile,

            @Parameter(description = "Application data",
                    required = true,
                    schema = @Schema(implementation = ApplicationCreateReqVO.class))
            @RequestPart("req") String jsonAsBody) {
        ApplicationCreateReqVO req = new ObjectMapper().convertValue(jsonAsBody, ApplicationCreateReqVO.class);
        int count = 0;
        if(cvFile == null) count ++;
        else {
            String url = "";//upload
            req.setCvUrl(url);
        }

        if(req.getCvUrl() == null || req.getCvUrl().isEmpty()) {
            count ++;
        }
        if(count == 2) throw new ServiceException("file or url cv must be passed", 500);

        applicationService.apply(1l, req);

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
