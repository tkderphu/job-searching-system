package site.viosmash.security;

import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;
import site.viosmash.constants.RoleTypeEnum;

import java.util.Collection;

/**
 * This service for check roles, permission
 */

public class SecurityService {

    public boolean isSuperAdmin() {
        UserSessionContext currentSession = SecurityUtils.getCurrentSession();

        if(!CollectionUtils.isEmpty(currentSession.getRoles())) {
            for(Role roleUser : currentSession.getRoles()) {
                if(roleUser.getRoleType().equals(RoleTypeEnum.SUPER_ADMIN)) return true;
            }
        }

        return false;
    }

    public boolean hasRole(String role) {
        UserSessionContext currentSession = SecurityUtils.getCurrentSession();

        if(CollectionUtils.isEmpty(currentSession.getRoles())) {
            return false;
        }

        for(Role roleUser : currentSession.getRoles()) {
            if(roleUser.getName().equals(role)) return true;
        }

        return false;
    }

    public boolean hasResource(String resource) {
        UserSessionContext currentSession = SecurityUtils.getCurrentSession();

        if(!CollectionUtils.isEmpty(currentSession.getRoles())) {
            for(Role roleUser : currentSession.getRoles()) {
                if(roleUser.getRoleType().equals(RoleTypeEnum.SUPER_ADMIN)) return true;
            }
        }

        if(!CollectionUtils.isEmpty(currentSession.getAuthorization().getResources())) {
           for(Collection<String> resources : currentSession.getAuthorization().getResources().values()) {
               for(String rs : resources) {
                   if(rs.equals(resource)) return true;
               }
           }
        }
        return false;
    }

    public boolean hasPermission(String resource, String scope) {

        UserSessionContext currentSession = SecurityUtils.getCurrentSession();

        Boolean hasResource = hasResource(resource);

        Boolean hasScope = false;

        if(CollectionUtils.isEmpty(currentSession.getAuthorization().getPermissions())) {
            hasScope = false;
        }

        for(var entry : currentSession.getAuthorization().getPermissions().entrySet()) {
            if(hasScope) break;
            if(resource.equals(entry.getKey())) {
                for(String resourceScope : entry.getValue()) {
                    if(resourceScope.equals(scope)) {
                        hasScope = true;
                        break;
                    }
                }
            }
        }

        return hasResource || hasScope;
    }
}
