package site.viosmash.controller.permission;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.permission.vo.ResourceCreateReqVO;
import site.viosmash.controller.permission.vo.ResourceRespVO;
import site.viosmash.dal.dataobject.Resource;
import site.viosmash.pojo.CommonResult;
import site.viosmash.pojo.PageResult;
import site.viosmash.service.permission.ResourceService;
import site.viosmash.utils.CollUtils;
import site.viosmash.utils.ObjectUtils;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@RestController
@RequiredArgsConstructor
@RequestMapping(ApiPath.RESOURCE)
@Tag(name = "Resource", description = "endpoint for managing resources(api)")
public class ResourceController {

    private final ResourceService resourceService;

    @PostMapping
    @Operation(summary = "create resource")
    public CommonResult<ResourceRespVO> createResource(
            @Valid @RequestBody ResourceCreateReqVO req)  {
        Resource resource = resourceService.createResource(req);
        return CommonResult.success(ObjectUtils.copy(resource, ResourceRespVO.class));
    }

    @Operation(summary = "get page resource")
    @GetMapping("/page")
    public CommonResult<PageResult<ResourceRespVO>> getPageResource(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "10") int limit
    ) {
        PageResult<Resource> pageResource = resourceService.getPageResource(page, limit);
        return CommonResult.success(new PageResult<>(
                page, limit, pageResource.getTotalPages(),
                CollUtils.convertList(pageResource.getList(), r -> {
                    return ObjectUtils.copy(r, ResourceRespVO.class);
                })
        ));
    }


}
