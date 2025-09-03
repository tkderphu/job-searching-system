package site.viosmash.controller.permission;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.permission.vo.RoleRespVO;
import site.viosmash.controller.permission.vo.UserRoleReqVO;
import site.viosmash.controller.permission.vo.UserRoleRespVO;
import site.viosmash.controller.user.vo.UserSimpleRespVO;
import site.viosmash.dal.dataobject.UserRole;
import site.viosmash.pojo.CommonResult;
import site.viosmash.pojo.PageResult;
import site.viosmash.service.permission.UserRoleService;
import site.viosmash.utils.CollUtils;
import site.viosmash.utils.ObjectUtils;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@RestController
@RequiredArgsConstructor
@RequestMapping(ApiPath.USER_ROLE)
@Tag(name = "UserRole", description = "endpoint for managing user role")
public class UserRoleController {

    private final UserRoleService userRoleService;


    @PostMapping
    @Operation(summary = "assign role to user")
    public CommonResult<UserRoleRespVO> createUserRole(
            @Valid @RequestBody UserRoleReqVO req
            ) {
        UserRole userRole = userRoleService.createUserRole(req);
        UserRoleRespVO userRoleRespVO = new UserRoleRespVO();
        BeanUtils.copyProperties(userRole, userRoleRespVO);
        return CommonResult.success(userRoleRespVO);
    }

    @GetMapping("/page")
    @Operation(summary = "get page user role by (userId/roleId)")
    @Parameter(name = "type", description = "type = user/role")
    @Parameter(name = "typeId", description = "id of user/role")
    public CommonResult<PageResult<UserRoleRespVO>> getPage(
            @RequestParam(value = "type", required = false) String type,
            @RequestParam(value = "typeId", required = false) Long typeId,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "10") int limit
    ) {
        PageResult<UserRole> pageUserRole = userRoleService.getPageUserRole(page, limit, type, typeId);

        return CommonResult.success(new PageResult<>(
                page, limit, pageUserRole.getTotalPages(),
                CollUtils.convertList(pageUserRole.getList(), r -> {
                    return new UserRoleRespVO()
                            .setUser(ObjectUtils.copy(r.getUser(), UserSimpleRespVO.class))
                            .setId(r.getId())
                            .setRole(ObjectUtils.copy(r.getRole(), RoleRespVO.class));
                })
        ));
    }


    @DeleteMapping("/{userRoleId}")
    @Operation(summary = "delete userRole")
    @Parameter(name = "userRoleId", description = "id of userRole")
    public CommonResult<Boolean> deleteUserRole(@PathVariable("userRoleId") Long userRoleId) {
        this.userRoleService.deleteUserRole(userRoleId);
        return CommonResult.success(true);
    }
}
