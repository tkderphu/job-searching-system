package site.viosmash.controller.permission.vo;

import lombok.Data;
import site.viosmash.controller.user.vo.UserSimpleRespVO;

@Data
public class PermissionRespVO {
    private Long id;
    private UserSimpleRespVO user;
    private ScopeRespVO scope;
    private ResourceRespVO resource;
}
