package site.viosmash.controller.company.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import org.aspectj.apache.bcel.classfile.Module;
import org.hibernate.validator.constraints.Length;
import site.viosmash.dal.dataobject.Company;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Schema(name = "Info about job - JobReqVO")
public class JobReqVO {

    private Long id;

    @NotNull
    private Long companyId;

    @Schema(description = "title of job", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty
    @Length(min = 5)
    private String title;

    @Schema(description = "min salary", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    private Float minRange;

    @Schema(description = "max salary", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    private Float maxRange;

    @Schema(description = "working address", requiredMode = Schema.RequiredMode.REQUIRED)
    @Length(min = 5, message = "address must at least 5 character")
    private String address;

    @Schema(description = "working experience(0-...)", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull
    private Float experience;

    @Schema(description = "job description", requiredMode = Schema.RequiredMode.REQUIRED)
    @Length(min = 5, message = "description must at least 5 character")
    private String description;


    @Schema(description = "number of recruiting", requiredMode = Schema.RequiredMode.REQUIRED)
    @Length(min = 1)
    private int numberOfRecruiting;

    @Schema(description = "position recruiting", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty
    private String position;

    @Schema(description = "education", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty
    private String education;

    @Schema(description = "working form", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty
    private String workingForm;

    @Schema(description = "other requirements about job", requiredMode = Schema.RequiredMode.REQUIRED)
    private Map<String, Object> otherRequirements;

    @Schema(description = "job due date", requiredMode =  Schema.RequiredMode.REQUIRED)
    @NotNull(message = "due date cant be null")
    private LocalDateTime dueDate;

}
