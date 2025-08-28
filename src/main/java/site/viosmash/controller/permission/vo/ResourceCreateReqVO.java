package site.viosmash.controller.permission.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
@Schema(name = "Info about resource - ResourceCreateReqVO")
public class ResourceCreateReqVO {
    @Schema(description = "name of resource", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "name can't be empty")
    private String name;

    @Schema(description = "endpoint of resource", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    private String endpoint;
}
