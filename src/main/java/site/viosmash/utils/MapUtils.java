package site.viosmash.utils;

import org.springframework.util.CollectionUtils;
import site.viosmash.pojo.KeyPair;

import java.util.*;

public class MapUtils {

    public static <K,V> Map<K, Set<V>> convertMap(Collection<KeyPair<K, V>> coll) {
        Map<K, Set<V>> map = new HashMap<>();
        if(CollectionUtils.isEmpty(coll)) return map;

        for(KeyPair<K, V> pair : coll) {
            if(map.containsKey(pair.getKey())) {
                map.get(pair.getKey()).add(pair.getValue());
            } else {
                map.put(pair.getKey(), new HashSet<>(List.of(pair.getValue())));
            }
        }

        return map;
    }
}
