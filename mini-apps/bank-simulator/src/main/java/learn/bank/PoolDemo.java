package learn.bank;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PoolDemo {

    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(2);

        for (int i = 1; i <= 5; i++) {
            int client = i;
            pool.submit(() -> {
                System.out.println(Thread.currentThread().getName() + ": клиент " + client);
            });
        }

        Bank bank = new Bank();
        Account asan = new Account(1, 1000);
        Account dana = new Account(2, 500);

        pool.submit(() -> {
            System.out.println("Аударым басталды");
            bank.transfer(asan, dana, 5000);
            System.out.println("Аударым бітті");
        });


        pool.shutdown();
    }
}