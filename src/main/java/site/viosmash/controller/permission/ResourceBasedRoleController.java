package site.viosmash.controller.permission;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.permission.vo.ResourceBasedRoleCreateReqVO;
import site.viosmash.controller.permission.vo.ResourceBasedRoleRespVO;
import site.viosmash.controller.permission.vo.ResourceRespVO;
import site.viosmash.controller.permission.vo.RoleRespVO;
import site.viosmash.dal.dataobject.ResourceBasedRole;
import site.viosmash.pojo.CommonResult;
import site.viosmash.pojo.PageResult;
import site.viosmash.service.permission.ResourceBasedRoleService;
import site.viosmash.utils.CollUtils;
import site.viosmash.utils.ObjectUtils;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@RequiredArgsConstructor
@RestController
@RequestMapping(ApiPath.RESOURCE_BASED_ROLE)
@Tag(name = "Resource Based Role", description = "endpoint for managing resources based role")
public class ResourceBasedRoleController {

    private final ResourceBasedRoleService resourceBasedRoleService;

    @PostMapping
    @Operation(summary = "create resource based role(assign resource to role)")
    public CommonResult<ResourceBasedRoleRespVO> createResourceBasedRole(
            @Valid @RequestBody ResourceBasedRoleCreateReqVO req
    ) {
        ResourceBasedRole resourceBasedRole = resourceBasedRoleService.createResourceBasedRole(req);
        ResourceBasedRoleRespVO res = convert(resourceBasedRole);
        return CommonResult.success(res);
    }

    @GetMapping("/page")
    @Operation(summary = "get page resource based role")
    @Parameter(name = "type", description = "type=(resource/role)")
    @Parameter(name = "typeId", description = "id of resource/role")
    public CommonResult<PageResult<ResourceBasedRoleRespVO>> getPage(
            @RequestParam(value = "type", required = false) String type,
            @RequestParam(value = "typeId", required = false) Long typeId,
            @RequestParam(value = "page",defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "10") int limit
    ) {
        PageResult<ResourceBasedRole> pageResourceBasedRole = resourceBasedRoleService.getPageResourceBasedRole(type, typeId, page, limit);

        return CommonResult.success(new PageResult<>(
                page, limit, pageResourceBasedRole.getTotalPages(),
                CollUtils.convertList(pageResourceBasedRole.getList(), this::convert)
        ));
    }

    private ResourceBasedRoleRespVO convert(ResourceBasedRole resourceBasedRole) {
        ResourceBasedRoleRespVO res = new ResourceBasedRoleRespVO();
        res.setId(resourceBasedRole.getId());
        res.setResource(ObjectUtils.copy(resourceBasedRole.getResource(), ResourceRespVO.class));
        res.setRole(ObjectUtils.copy(resourceBasedRole.getRole(), RoleRespVO.class));
        return res;
    }
}
