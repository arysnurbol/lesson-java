package learn.shop;

public class Warehouse {

    private int boxes;

    public Warehouse(int boxes) {
        this.boxes = boxes;
    }

    public int getBoxes() {
        return boxes;
    }

    public void moveTo(Warehouse other, int count) {
        synchronized (this) {
            synchronized (other) {
                boxes -= count;
                other.boxes += count;
            }
        }
    }
}
