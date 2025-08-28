package site.viosmash.controller.permission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(name = "Info about role of user - UserRoleReqVO")
public class UserRoleReqVO {
    @Schema(description = "user", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "user can't be null")
    private Long userId;

    @Schema(description = "role", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "role can't be null")
    private Long roleId;
}
