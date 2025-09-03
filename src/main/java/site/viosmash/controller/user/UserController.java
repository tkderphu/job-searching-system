package site.viosmash.controller.user;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.user.vo.UserCreateReqVO;
import site.viosmash.controller.user.vo.UserDetailRespVO;
import site.viosmash.dal.dataobject.User;
import site.viosmash.pojo.CommonResult;
import site.viosmash.pojo.PageResult;
import site.viosmash.service.user.UserService;
import site.viosmash.utils.CollUtils;

@RestController
@RequiredArgsConstructor
@RequestMapping(ApiPath.USER)
@Tag(name = "User", description = "endpoint for managing users")
public class UserController {
    private final UserService userService;


    @PostMapping
    @Operation(summary = "create new user")
    @PermitAll
    public CommonResult<Long> createUser(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Info about user"
            )
            @Valid @RequestBody UserCreateReqVO req) {
        User user = userService.createUser(req);
        return CommonResult.success(user.getId());
    }


    @GetMapping("/page")
//    @PreAuthorize("@ss.hasPermission('user','get-page-user')")
    public CommonResult<PageResult<UserDetailRespVO>> getPageUser(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "page", defaultValue = "1") int page,
            @RequestParam(value = "limit", defaultValue = "10") int limit
    ) {
        PageResult<User> pageUser = userService.getPageUser(keyword, page, limit);
        return CommonResult.success(new PageResult<>(
                page, limit, pageUser.getTotalPages(),
                CollUtils.convertList(pageUser.getList(), u -> {
                    UserDetailRespVO res = new UserDetailRespVO();
                    BeanUtils.copyProperties(u, res);
                    return res;
                })
        ));
    }

}
