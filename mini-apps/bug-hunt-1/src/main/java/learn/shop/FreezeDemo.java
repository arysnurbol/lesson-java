package learn.shop;

public class FreezeDemo {

    public static void main(String[] args) {
        Warehouse almaty = new Warehouse(1, 1_000_000);
        Warehouse astana = new Warehouse(2, 1_000_000);

        new Thread(() -> {
            for (int i = 0; i < 100_000; i++) {
                almaty.moveTo(astana, 1);
            }
        }).start();

        new Thread(() -> {
            for (int i = 0; i < 100_000; i++) {
                astana.moveTo(almaty, 1);
            }
        }).start();
    }
}