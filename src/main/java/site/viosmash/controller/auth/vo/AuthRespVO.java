package site.viosmash.controller.auth.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthRespVO {
    private String accessToken;
    private String refreshToken;


}
