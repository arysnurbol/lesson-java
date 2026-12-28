package learn.shop;

import java.util.HashMap;
import java.util.Map;

public class Stock {

    private final Map<Product, Integer> counts = new HashMap<>();

    public void put(Product product, int count) {
        counts.put(product, count);
    }

    public int count(Product product) {
        return counts.getOrDefault(product, 0);
    }
}
