package site.viosmash.controller.company.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
import org.aspectj.apache.bcel.classfile.Module;
import org.hibernate.validator.constraints.Length;
import site.viosmash.constants.RegexPattern;

import java.util.List;

@Data
@Schema(name = "Info about company - CompanyReqVO")
public class CompanyReqVO {

    @Schema(description = "name of company", requiredMode = Schema.RequiredMode.REQUIRED)
    @Length(min = 10, message = "name of company at least 10 character")
    private String name;

    @Schema(description = "website of company", requiredMode = Schema.RequiredMode.REQUIRED)
    @Pattern(regexp = RegexPattern.URL_REGEX, message = "your url invalid")
    private String url;

    @Length(min = 25)
    @Schema(description = "min size of company", requiredMode = Schema.RequiredMode.REQUIRED)
    private int minSize;

    @Length(max = 25)
    @Schema(description = "max size of company", requiredMode = Schema.RequiredMode.REQUIRED)
    private int maxSize;

    @Length(min = 4, message = "address at least 4 character")
    @Schema(description = "address of company", requiredMode = Schema.RequiredMode.REQUIRED)
    private String address;

    @Length(min = 50, message = "description at least 50 character")
    @Schema(description = "company description", requiredMode = Schema.RequiredMode.REQUIRED)
    private String description;

    @Size(min = 1, message = "company have at least one field")
    @Schema(description = "fields of company", requiredMode = Schema.RequiredMode.REQUIRED)
    private List<Long> fieldIds;
}
