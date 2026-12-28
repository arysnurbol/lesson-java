package learn.shop;

public class Discount {

    public long finalPrice(long price, int percent) {
        long discount = price * percent / 100;
        return price - discount;
    }
}
