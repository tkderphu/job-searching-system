package site.viosmash.controller.permission.vo;

import lombok.Data;
import site.viosmash.constants.RoleTypeEnum;

@Data
public class RoleRespVO {
    private Long id;
    private String name;
    private RoleTypeEnum roleType;
}
