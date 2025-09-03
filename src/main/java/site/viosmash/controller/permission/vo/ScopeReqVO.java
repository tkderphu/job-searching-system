package site.viosmash.controller.permission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
@Schema(name = "Info about Scope - ScopeReqVO")
public class ScopeReqVO {
    @Schema(description = "scope name", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "name of scope can't be null")
    private String name;

    private String description;
}
