package learn.shop;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class StockTest {

    @Test
    void countsProductInStock() {
        Stock stock = new Stock();

        stock.put(new Product("Футболка", "M"), 5);

        assertThat(stock.count(new Product("Футболка", "M"))).isEqualTo(5);
    }
}