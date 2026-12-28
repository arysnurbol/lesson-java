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

    @Test
    void evictsOldestEntryWhenFull() {
        LruCache<Integer, String> cache = new LruCache<>(2);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C");

        assertThat(cache.get(1)).as("A өшірілуі керек еді").isEmpty();
        assertThat(cache.get(2)).contains("B");
        assertThat(cache.get(3)).contains("C");
    }

    @Test
    void updatingExistingKeyDoesNotEvict() {
        LruCache<Integer, String> cache = new LruCache<>(2);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(1, "D");

        assertThat(cache.get(1)).as("A-ның мәні жаңа болуы керек").contains("D");
        assertThat(cache.get(2)).as("B орнында қалуы керек").contains("B");
    }

    @Test
    void readKeyIsNotEvicted() {
        LruCache<Integer, String> cache = new LruCache<>(2);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.get(1);
        cache.put(3, "C");

        assertThat(cache.get(1)).as("1 жаңа ғана оқылды, қалуы керек").contains("A");
        assertThat(cache.get(2)).as("2 ең ескісі, өшуі керек").isEmpty();
        assertThat(cache.get(3)).contains("C");
    }

    @Test
    void updatedKeyBecomesNewest() {
        LruCache<Integer, String> cache = new LruCache<>(2);
        cache.put(1, "A");
        cache.put(2, "B");

        cache.put(1, "C");
        cache.put(3, "D");

        assertThat(cache.get(1)).as("1-дің мәні ауысты").contains("C");
        assertThat(cache.get(2)).as("2 ең ескісі, өшуі керек").isEmpty();
        assertThat(cache.get(3)).as("3 жаңа қосылды").contains("D");
    }

    @Test
    void missingKeyDoesNotAffectEviction() {
        LruCache<Integer, String> cache = new LruCache<>(2);

        cache.get(99);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.put(3, "C");

        assertThat(cache.get(1)).as("1 ең ескісі, өшуі керек").isEmpty();
        assertThat(cache.get(2)).as("2 қалуы керек").contains("B");
        assertThat(cache.get(3)).as("3 жаңа қосылды").contains("C");
    }

    private static class BookId {
        private final int number;

        private BookId(int number) {
            this.number = number;
        }

        @Override
        public boolean equals(Object other) {
            if (!(other instanceof BookId)) {    // бұл мүлде кітап емес
                return false;
            }

            BookId that = (BookId) other;        // екінші кітап
            return this.number == that.number;                            // нөмірлері бірдей ме?
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(this.number);    // сөре неге байланысты болуы керек?
        }
    }

    @Test
    void findsValueByOwnClassKey() {
        LruCache<BookId, String> cache = new LruCache<>(2);
        cache.put(new BookId(1), "Java");

        assertThat(cache.get(new BookId(1))).contains("Java");
    }
}
