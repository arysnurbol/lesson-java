package learn.shop;

public class Warehouse {

    private int id;
    private int boxes;

    public Warehouse(int id, int boxes) {
        this.id = id;
        this.boxes = boxes;
    }

    public int getId() {
        return id;
    }

    public int getBoxes() {
        return boxes;
    }

    public void moveTo(Warehouse other, int count) {
        Warehouse first = this;
        Warehouse second = other;

        if (first.id > second.id) {
            first = other;
            second = this;
        }

        synchronized (first) {
            synchronized (second) {
                boxes -= count;
                other.boxes += count;
            }
        }
    }
}
