package site.viosmash.controller.permission.vo;

import lombok.Data;
import lombok.experimental.Accessors;
import site.viosmash.controller.user.vo.UserSimpleRespVO;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@Data
@Accessors(chain = true)
public class UserRoleRespVO {
    private Long id;
    private UserSimpleRespVO user;
    private RoleRespVO role;
}
