package site.viosmash.utils;

/**
 * @author Nguyen Quang Phu
 * @since 04/09/2025
 */
public class StringUtils {
    public static Boolean isEmpty(String str) {
        if(str == null || str.isEmpty()) return true;
        return false;
    }
}
