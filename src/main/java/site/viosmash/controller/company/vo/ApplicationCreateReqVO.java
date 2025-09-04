package site.viosmash.controller.company.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@Data
public class ApplicationCreateReqVO {

    @NotNull
    @Schema(description = "job", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long jobId;

    @Schema(description = "introduction")
    private String introduction;

    private String cvUrl;
}
