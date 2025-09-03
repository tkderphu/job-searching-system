package site.viosmash.utils;

import org.springframework.beans.BeanUtils;

import java.lang.reflect.Constructor;

/**
 * @author Nguyen Quang Phu
 * @since 03/09/2025
 */
public class ObjectUtils {
    public static <T> T copy(Object source, Class<T> targetClass) {
        try {
            Constructor<T> constructor = targetClass.getConstructor();
            T targetObject = constructor.newInstance();
            BeanUtils.copyProperties(source, targetObject);
            return targetObject;
        } catch (Exception e) {
            return null;
        }
    }

}
