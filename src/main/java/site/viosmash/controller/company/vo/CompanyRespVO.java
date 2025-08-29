package site.viosmash.controller.company.vo;

import lombok.Data;

@Data
public class CompanyRespVO {
    private Long id;
    private String name;
    private String url;
    private int minSize;
    private int maxSize;

    private String address;

    private String description;
}
