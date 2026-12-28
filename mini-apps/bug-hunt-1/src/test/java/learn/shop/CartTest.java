package learn.shop;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CartTest {

    @Test
    void removesSoldOutItems() {
        Cart cart = new Cart();
        cart.add(new Item("Сүт", false));
        cart.add(new Item("Нан", true));
        cart.add(new Item("Шай", true));

        cart.removeSoldOut();

        assertThat(cart.getItems()).hasSize(2);
    }
}