package learn.cache;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class LruCacheTest {

    @Test
    void returnsStoredValue() {
        LruCache<Integer, String> book = new LruCache<>(1);
        book.put(1, "Java");
        Optional<String> result = book.get(1);
        assertThat(result).contains("Java");
    }

    @Test
    void returnsEmptyForMissingKey() {
        LruCache<Integer, String> item = new LruCache<>(2);
        Optional<String> result = item.get(2);
        assertThat(result).isEmpty();
    }

    @Test
    void rejectsCapacityBelowOne() {
        assertThatThrownBy(() -> new LruCache<>(0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> new LruCache<>(-1))
                .isInstanceOf(IllegalArgumentException.class);
    }

}
