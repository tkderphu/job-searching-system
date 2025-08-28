package site.viosmash.security;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Data
public class Authorization {
    /**
     * {role => [resources}
     */
    private Map<String, Set<String>> resources;

    /**
     * {resource => [scopes]}
     */
    private Map<String, Set<String>> permissions;

    public Authorization() {
    }

    public Authorization(Map<String, Set<String>> resources, Map<String, Set<String>> permissions) {
        this.resources = resources;
        this.permissions = permissions;
    }

}
