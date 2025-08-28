package site.viosmash.controller.permission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(name = "Assign resource to role - ResourceBasedRoleCreateReqVO")
public class ResourceBasedRoleCreateReqVO {

    @NotNull(message = "resource can't be null")
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED, description = "resource")
    private Long resourceId;

    @NotNull(message = "role can't be null")
    @Schema(requiredMode = Schema.RequiredMode.REQUIRED, description = "role")
    private Long roleId;
}
