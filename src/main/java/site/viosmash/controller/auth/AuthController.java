package site.viosmash.controller.auth;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.security.PermitAll;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import site.viosmash.constants.ApiPath;
import site.viosmash.controller.auth.vo.AuthLoginReqVO;
import site.viosmash.controller.auth.vo.AuthRespVO;
import site.viosmash.pojo.CommonResult;
import site.viosmash.service.auth.AuthService;

@RestController
@RequestMapping(ApiPath.AUTH)
@Tag(name = "Authentication", description = "endpoint for managing authentication")
@RequiredArgsConstructor
public class AuthController {

    private final  AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "login system")
    @PermitAll
    public CommonResult<AuthRespVO> login(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Info about credential"
            )
            @Valid @RequestBody AuthLoginReqVO req) {
        AuthRespVO authResp = authService.login(req.getUsername(), req.getPassword());
        return CommonResult.success(authResp);
    }

    @GetMapping("/refresh")
    @Operation(summary = "get access token")
    @PermitAll
    public CommonResult<AuthRespVO> refresh(@RequestParam("refreshToken") String refreshToken) {
        AuthRespVO authResp = authService.refreshAccessToken(refreshToken);
        return CommonResult.success(authResp);
    }

    @PostMapping("/logout")
    @Operation(summary = "logout")
    public CommonResult<Void> logout(HttpServletRequest request) {
        String accessToken = "";
        authService.logout(accessToken);
        return CommonResult.success(null);
    }
}
