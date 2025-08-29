package site.viosmash.security;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.context.SecurityContextHolder;

public class SecurityUtils {
    public static   String TOKEN_TYPE = "Bearer ";
    public static   String AUTHORIZATION_HEADER = "Authorization";

    public static String obtainToken(HttpServletRequest request) {
        String authHeader = request.getHeader(AUTHORIZATION_HEADER);
        if(authHeader == null || !authHeader.startsWith(TOKEN_TYPE)) return null;
        return authHeader.substring(7);
    }

    public static UserSessionContext getCurrentSession() {
        UserSessionContext context = (UserSessionContext) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
        return context;
    }

    public static Long getUserLoggedInId() {
        UserSessionContext currentSession = getCurrentSession();
        return currentSession != null ? currentSession.getId() : null;
    }
    public static String getUserLoggedInUsername() {
        UserSessionContext currentSession = getCurrentSession();
        return currentSession != null ? currentSession.getUsername() : null;
    }
}
