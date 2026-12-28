package learn.shop;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class OrderNumbersTest {

    @Test
    void givesDifferentNumbersToManyThreads() throws InterruptedException {
        OrderNumbers numbers = new OrderNumbers();

        Runnable work = () -> {
            for (int i = 0; i < 100_000; i++) {
                numbers.next();
            }
        };

        Thread first = new Thread(work);
        Thread second = new Thread(work);

        // 1. екі thread-ті де баста
        first.start();
        second.start();

        first.join();
        second.join();

        assertThat(numbers.next()).isEqualTo(200_001);
    }
}