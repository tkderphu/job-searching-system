package site.viosmash.controller.company.vo;

import lombok.Data;
import site.viosmash.dal.dataobject.Company;

import java.time.LocalDateTime;
import java.util.Map;

@Data
public class JobRespVO {
    private Long id;
    private String title;

    private Float minRange;
    private Float maxRange;
    private String address;
    private Float experience;

    private String description;


    private int numberOfRecruiting;
    private String position;
    private String education;
    private String workingForm;

    private Map<String, String> otherRequirements;

    private LocalDateTime dueDate;


    private Company company;
}
