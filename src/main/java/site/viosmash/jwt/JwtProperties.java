package site.viosmash.jwt;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

@Data
@ConfigurationProperties(prefix = "web.jwt")
public class JwtProperties {
    private Long accessToken;
    private Long refreshToken;
    private String secretKey;
}
