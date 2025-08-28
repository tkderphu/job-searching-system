package site.viosmash.controller.permission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(name = "Info permission of user - PermissionCreateReqVO")
public class PermissionCreateReqVO {

    @Schema(description = "scope", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "scope can't be null")
    private Long scopeId;

    @Schema(description = "resource", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "resource can't be null")
    private Long resourceId;

    @NotNull(message = "user can't be null")
    @Schema(description = "user", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long userId;
}
