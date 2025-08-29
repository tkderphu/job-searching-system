package site.viosmash.controller.auth.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Schema(name = "Info to login - AuthLoginReqVO")
public class AuthLoginReqVO {

    @Length(min = 4, message = "username must has at least 4 character")
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED, description = "username", defaultValue = "admin")
    private String username;

    @Length(min = 8, message = "password must has at least 8 character")
    @Schema(description = "password", defaultValue = "password")
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
