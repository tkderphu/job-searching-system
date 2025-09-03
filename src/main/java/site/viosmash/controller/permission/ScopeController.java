package site.viosmash.controller.permission;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.permission.vo.ScopeReqVO;
import site.viosmash.controller.permission.vo.ScopeRespVO;
import site.viosmash.dal.dataobject.Scope;
import site.viosmash.pojo.CommonResult;
import site.viosmash.pojo.PageResult;
import site.viosmash.service.permission.ScopeService;
import site.viosmash.utils.CollUtils;
import site.viosmash.utils.ObjectUtils;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@RequiredArgsConstructor
@RestController
@RequestMapping(ApiPath.SCOPE)
@Tag(name = "Scope", description = "endpoint for managing resources scopes")
public class ScopeController {

    private final ScopeService scopeService;


    @PostMapping
    @Operation(summary = "create new scope")
    public CommonResult<ScopeRespVO> createScope(@Valid @RequestBody ScopeReqVO req) {
        Scope scope = scopeService.createScope(req);
        return CommonResult.success(ObjectUtils.copy(scope, ScopeRespVO.class));
    }


    @GetMapping("/page")
    @Operation(summary = "get page scope")
    public CommonResult<PageResult<ScopeRespVO>> getPageScope(
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "10") int limit
    ) {
        PageResult<Scope> pageScope = scopeService.getPageScope(page, limit);
        return CommonResult.success(new PageResult<>(
                page, limit, pageScope.getTotalPages(),
                CollUtils.convertList(pageScope.getList(), r -> {
                    return ObjectUtils.copy(r, ScopeRespVO.class);
                })
        ));
    }
}
