package site.viosmash.controller.user.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
@Schema(name = "Info about user - UserCreateReqVO")
public class UserCreateReqVO {
    @Schema(description = "username is used for login", requiredMode = Schema.RequiredMode.REQUIRED, defaultValue = "admin")
    @Size(min = 4, message = "Username must has at least 4 character")
    private String username;

    @Schema(description = "password", requiredMode = Schema.RequiredMode.REQUIRED, defaultValue = "password")
    @Size(min = 8, message = "Password must has at least 8 character")
    private String password;

    @NotEmpty(message = "first name cant be empty")
    @Schema(description = "your name", requiredMode = Schema.RequiredMode.REQUIRED, defaultValue = "admin")
    private String firstName;

    @Size(min = 4, message = "last name must has at least 4 character")
    @Schema(description = "your last name", requiredMode = Schema.RequiredMode.REQUIRED, defaultValue = "admin")
    private String lastName;

    @Pattern(regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$", message = "Your email invalid")
    @Schema(description = "email is used when you forgot password", requiredMode = Schema.RequiredMode.REQUIRED, defaultValue = "admin")
    private String email;
}
