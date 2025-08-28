package site.viosmash.controller.user;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.user.vo.UserCreateReqVO;
import site.viosmash.dal.dataobject.User;
import site.viosmash.pojo.CommonResult;
import site.viosmash.service.user.UserService;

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
}
