package learn.cache;

import java.util.HashMap;
import java.util.Optional;

public class LruCache<K, V> {

    private final HashMap<K, V> hashMap = new HashMap<>();
    private final int capacity;

    public LruCache(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Сыйымдылық кемінде 1 болуы керек: " + capacity);
        }
        this.capacity = capacity;
    }

    public void put(K key, V value) {
        hashMap.put(key, value);
    }

    public Optional<V> get(K key) {
        return Optional.ofNullable(hashMap.get(key));
    }
}
