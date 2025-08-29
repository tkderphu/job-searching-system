package site.viosmash.controller.permission;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;
import site.viosmash.constants.ApiPath;
import site.viosmash.constants.RoleTypeEnum;
import site.viosmash.controller.permission.vo.RoleCreateReqVO;
import site.viosmash.controller.permission.vo.RoleRespVO;
import site.viosmash.dal.dataobject.Role;
import site.viosmash.pojo.CommonResult;
import site.viosmash.pojo.PageResult;
import site.viosmash.service.permission.RoleService;
import site.viosmash.utils.CollUtils;

@RequiredArgsConstructor
@RestController
@RequestMapping(ApiPath.ROLE)
@Tag(name = "Role", description = "endpoint for managing roles")
public class RoleController {

    private final RoleService roleService;


    @PostMapping
    @Operation(summary = "create new role")
    public CommonResult<RoleRespVO> createRole(@Valid @RequestBody RoleCreateReqVO req) {
        Role role = roleService.createRole(req);
        RoleRespVO resp = new RoleRespVO();
        BeanUtils.copyProperties(role, resp);
        return CommonResult.success(resp);
    }

    @GetMapping("/page")
    @Operation(summary = "get page role")
    public CommonResult<PageResult<RoleRespVO>> getPageRole(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "10") int limit,
            @RequestParam(value = "roleType", required = false) RoleTypeEnum roleType) {
        PageResult<Role> pageRole = roleService.getPageRole(page, limit, roleType);

        return CommonResult.success(new PageResult<>(
                page, limit, pageRole.getTotalPages(),
                CollUtils.convertList(pageRole.getList(), role -> {
                    RoleRespVO resp = new RoleRespVO();
                    BeanUtils.copyProperties(role, resp);
                    return resp;
                }).stream().toList()
        ));
    }

}
