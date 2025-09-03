package site.viosmash.controller.user.vo;

import lombok.Data;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
@Data
public class UserDetailRespVO extends UserSimpleRespVO{
    private String username;
    private String email;
}
