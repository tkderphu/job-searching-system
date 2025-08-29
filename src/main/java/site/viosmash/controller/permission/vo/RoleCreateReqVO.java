package site.viosmash.controller.permission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;
import site.viosmash.constants.RoleTypeEnum;

@Data
@Schema(name = "Info about role - RoleCreateReVO")
public class RoleCreateReqVO {

    @Schema(description = "name of role", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "name can't be null")
    private String name;

    @Schema(description = "role type", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private RoleTypeEnum roleType = RoleTypeEnum.MEMBER;

    @Schema(description = "default role auto assign when new user is created",requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private Boolean defaultRole = false;
}
