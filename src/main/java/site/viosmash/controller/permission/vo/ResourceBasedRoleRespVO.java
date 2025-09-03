package site.viosmash.controller.permission.vo;

import lombok.Data;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@Data
public class ResourceBasedRoleRespVO {
    private Long id;
    private ResourceRespVO resource;
    private RoleRespVO role;
}
