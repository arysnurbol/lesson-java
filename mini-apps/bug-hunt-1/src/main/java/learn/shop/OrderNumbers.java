package learn.shop;

public class OrderNumbers {

    private int last = 0;

    public int next() {
        last++;
        return last;
    }
}
