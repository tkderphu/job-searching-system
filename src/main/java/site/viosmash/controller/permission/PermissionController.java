package site.viosmash.controller.permission;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.permission.vo.PermissionCreateReqVO;
import site.viosmash.controller.permission.vo.PermissionRespVO;
import site.viosmash.dal.dataobject.Permission;
import site.viosmash.pojo.CommonResult;
import site.viosmash.pojo.PageResult;
import site.viosmash.service.permission.PermissionService;
import site.viosmash.utils.CollUtils;

@RequiredArgsConstructor
@RequestMapping(ApiPath.PERMISSION)
@Tag(name = "Permission", description = "endpoint for managing user permission")
public class PermissionController {


    private final PermissionService permissionService;

    @PostMapping
    @Operation(summary = "Create permission for user")
    @PreAuthorize("@ss.isSuperAdmin()")
    public CommonResult<PermissionRespVO> createPermission(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Info about permission"
            )
            @Valid @RequestBody PermissionCreateReqVO req) {
        Permission permission = permissionService.createPermission(req);

        PermissionRespVO resp = new PermissionRespVO();
        BeanUtils.copyProperties(resp, permission);

        return CommonResult.success(resp);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("@ss.isSuperAdmin()")
    @Operation(summary = "delete permission")
    public CommonResult<Void> deletePermission(@PathVariable("id") Long id) {
        permissionService.delete(id);
        return CommonResult.success(null);
    }


    @GetMapping("/page")
    @Operation(summary = "get page permission")
    @PreAuthorize("@ss.hasResource('permission', 'get-page-permission')")
    public CommonResult<PageResult<PermissionRespVO>> getPagePermission(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "10") int limit
    ) {
        PageResult<Permission> result = permissionService.getPagePermission(page, limit);

        return CommonResult.success(new PageResult<>(
                page, limit, result.getTotalPages(),
                CollUtils.convertList(result.getList(), permission -> {
                   PermissionRespVO resp = new PermissionRespVO();
                   BeanUtils.copyProperties(permission, resp);
                   return resp;
                }).stream().toList()
        ));
    }


}
