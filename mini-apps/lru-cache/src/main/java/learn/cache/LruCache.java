package learn.cache;

import java.util.HashMap;
import java.util.Optional;

public class LruCache<K, V> {

    private final HashMap<K, V> hashMap = new HashMap<>();

    public void put(K key, V value) {
        hashMap.put(key, value);
    }

    public Optional<V> get(K key) {
        return Optional.ofNullable(hashMap.get(key));
    }
}
