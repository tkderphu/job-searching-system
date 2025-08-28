package site.viosmash.security;

import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

@Data
@Accessors(chain = true)
public class UserSessionContext {
    private Long id;
    private String username;
    private String email;
    private String refreshTokenId;
    private Set<Role> roles;
    private Authorization authorization;
}
