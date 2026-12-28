package learn.shop;

import java.util.ArrayList;
import java.util.List;

public class Cart {

    private final List<Item> items = new ArrayList<>();

    public void add(Item item) {
        items.add(item);
    }

    public void removeSoldOut() {
        for (Item item : items) {
            if (!item.inStock()) {
                items.remove(item);
            }
        }
    }

    public List<Item> getItems() {
        return items;
    }
}
