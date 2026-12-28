package learn.shop;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class DiscountTest {

    @Test
    void appliesTwentyPercent() {
        Discount discount = new Discount();

        long price = discount.finalPrice(1000, 20);

        assertThat(price).isEqualTo(800);
    }
}