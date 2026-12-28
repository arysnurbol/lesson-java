package learn.cache;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class LruCache<K, V> {

    private final HashMap<K, V> hashMap = new HashMap<>();
    private final int capacity;
    private final List<K> order = new ArrayList<>();

    public LruCache(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Сыйымдылық кемінде 1 болуы керек: " + capacity);
        }
        this.capacity = capacity;
    }

    public void put(K key, V value) {
        boolean isNewKey = !hashMap.containsKey(key);

        if (isNewKey && hashMap.size() == capacity) {
            K oldest = order.remove(0);
            hashMap.remove(oldest);
        }

        hashMap.put(key, value);
        order.remove(key);
        order.add(key);
    }

    public Optional<V> get(K key) {
        if (hashMap.containsKey(key)) {
            order.remove(key);
            order.add(key);
        }

        return Optional.ofNullable(hashMap.get(key));
    }
}
