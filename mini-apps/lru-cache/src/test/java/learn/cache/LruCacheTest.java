package learn.cache;

import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

public class LruCacheTest {

    @Test
    void returnsStoredValue() {
        LruCache<Integer, String> book = new LruCache<>();
        book.put(1, "Java");
        Optional<String> result = book.get(1);
        assertThat(result).contains("Java");
    }

    @Test
    void returnsEmptyForMissingKey() {
        LruCache<Integer, String> item = new LruCache<>();
        Optional<String> result = item.get(2);
        assertThat(result).isEmpty();
    }
}
