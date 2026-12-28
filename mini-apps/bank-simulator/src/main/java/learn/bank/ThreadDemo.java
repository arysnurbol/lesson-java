package learn.bank;

public class ThreadDemo {

    public static void main(String[] args) {
        Thread first = new Thread(() -> {
            for (int i = 1; i <= 200; i++) {
                System.out.println("1-кассир: " + i);
            }
        });

        Thread second = new Thread(() -> {
            for (int i = 1; i <= 200; i++) {
                System.out.println("2-кассир: " + i);
            }
        });

        first.start();
        second.start();
    }
}