package site.viosmash.service.auth;

import site.viosmash.controller.auth.vo.AuthRespVO;

public interface AuthService {
    AuthRespVO login(String username, String password);
    AuthRespVO refreshAccessToken(String refreshToken);
    void logout(String accessToken);
}
