package learn.shop;

public class Discount {

    public long finalPrice(long price, int percent) {
        long discount = percent / 100 * price;
        return price - discount;
    }
}
