package learn.shop;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class WarehouseTest {

    @Test
    void oppositeMovesFinish() throws InterruptedException {
        Warehouse almaty = new Warehouse(1, 1_000_000);
        Warehouse astana = new Warehouse(2, 1_000_000);

        Thread first = new Thread(() -> {
            for (int i = 0; i < 100_000; i++) {
                almaty.moveTo(astana, 1);
            }
        });

        Thread second = new Thread(() -> {
            for (int i = 0; i < 100_000; i++) {
                astana.moveTo(almaty, 1);
            }
        });

        first.setDaemon(true);
        second.setDaemon(true);

        first.start();
        second.start();

        first.join(3000);
        second.join(3000);

        assertThat(first.isAlive()).isFalse();
        assertThat(second.isAlive()).isFalse();
    }
}