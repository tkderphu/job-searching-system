package site.viosmash.utils;

import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.function.Function;

public class CollUtils {
    public static <T, E> List<T> convertList(Collection<E> coll, Function<E, T> func) {
        if(CollectionUtils.isEmpty(coll)) {
            return Collections.emptyList();
        }

        List<T> list = new ArrayList<>();
        for(E e : coll) {
            if(e != null) {
                list.add(func.apply(e));
            }
        }
        return list;
    }

    public static <T, E> Set<T> convertSet(Collection<E> coll, Function<E, T> func) {
        if(CollectionUtils.isEmpty(coll)) {
            return Collections.emptySet();
        }

        Set<T> set = new HashSet<>();
        for(E e : coll) {
            if(e != null) {
                set.add(func.apply(e));
            }
        }
        return set;
    }
}
