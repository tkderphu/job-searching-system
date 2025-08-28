package site.viosmash.security;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import site.viosmash.constants.RoleTypeEnum;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Role {
    private String name;
    private RoleTypeEnum roleType;
}
