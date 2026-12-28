package learn.bank;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.Future;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.CompletableFuture;

class BankTest {

    @Test
    void transferMovesMoney() {
        Bank bank = new Bank();
        Account asan = new Account(1, 1000);
        Account dana = new Account(2, 500);

        bank.transfer(asan, dana, 300);

        assertThat(asan.getBalance()).isEqualTo(700);
        assertThat(dana.getBalance()).isEqualTo(800);
    }

    @Test
    void rejectsAmountBelowOne() {
        Bank bank = new Bank();
        Account asan = new Account(1, 1000);
        Account dana = new Account(2, 500);

        assertThatThrownBy(() -> bank.transfer(asan, dana, 0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> bank.transfer(asan, dana, -200))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsTransferBiggerThanBalance() {
        Bank bank = new Bank();
        Account asan = new Account(1, 1000);
        Account dana = new Account(2, 500);

        assertThatThrownBy(() -> bank.transfer(asan, dana, 1500))
                .isInstanceOf(IllegalStateException.class);

        assertThat(asan.getBalance()).isEqualTo(1000);
        assertThat(dana.getBalance()).isEqualTo(500);
    }

    @Test
    void totalStaysSameWithManyThreads() throws InterruptedException {
        Bank bank = new Bank();
        Account asan = new Account(1, 1_000_000);
        Account dana = new Account(2, 0);

        Runnable work = () -> {
            for (int i = 0; i < 100_000; i++) {
                bank.transfer(asan, dana, 1);
            }
        };

        Thread first = new Thread(work);
        Thread second = new Thread(work);

        first.start();
        second.start();

        first.join();
        second.join();

        assertThat(asan.getBalance()).isEqualTo(800_000);
        assertThat(dana.getBalance()).isEqualTo(200_000);
    }

    @Test
    void oppositeTransfersFinish() throws InterruptedException {
        Bank bank = new Bank();
        Account asan = new Account(1, 1_000_000);
        Account dana = new Account(2, 1_000_000);

        Thread first = new Thread(() -> {
            for (int i = 0; i < 100_000; i++) {
                bank.transfer(asan, dana, 1);
            }
        });

        Thread second = new Thread(() -> {
            for (int i = 0; i < 100_000; i++) {
                bank.transfer(dana, asan, 1);
            }
        });

        first.setDaemon(true);
        second.setDaemon(true);

        first.start();
        second.start();

        first.join(3000);
        second.join(3000);

        assertThat(first.isAlive()).isFalse();
        assertThat(second.isAlive()).isFalse();
    }

    @Test
    void totalStaysSameWithPool() throws InterruptedException {
        Bank bank = new Bank();
        Account asan = new Account(1, 1_000_000);
        Account dana = new Account(2, 0);

        ExecutorService pool = Executors.newFixedThreadPool(4);

        for (int i = 0; i < 100_000; i++) {
            pool.submit(() -> bank.transfer(asan, dana, 1));
        }
        pool.shutdown();
        boolean finished = pool.awaitTermination(10, TimeUnit.SECONDS);
        assertThat(finished).isTrue();

        assertThat(asan.getBalance()).isEqualTo(900_000);
        assertThat(dana.getBalance()).isEqualTo(100_000);
    }

    @Test
    void taskReturnsBalance() throws Exception {
        Bank bank = new Bank();
        Account asan = new Account(1, 1000);
        Account dana = new Account(2, 500);

        ExecutorService pool = Executors.newFixedThreadPool(2);

        Future<Long> ticket = pool.submit(() -> {
            bank.transfer(asan, dana, 300);
            return asan.getBalance();
        });

        long balance = ticket.get();
        pool.shutdown();

        assertThat(balance).isEqualTo(700);
    }

    @Test
    void failedTransferIsKeptInFuture() {
        Bank bank = new Bank();
        Account asan = new Account(1, 1000);
        Account dana = new Account(2, 500);

        ExecutorService pool = Executors.newFixedThreadPool(2);

        Future<?> ticket = pool.submit(() -> bank.transfer(asan, dana, 5000));
        pool.shutdown();

        assertThatThrownBy(() -> ticket.get())
                .isInstanceOf(ExecutionException.class)
                .hasCauseInstanceOf(IllegalStateException.class);

        assertThat(asan.getBalance()).isEqualTo(1000);
    }

    @Test
    void chainsTwoActions() {
        Bank bank = new Bank();
        Account asan = new Account(1, 1000);
        Account dana = new Account(2, 500);

        ExecutorService pool = Executors.newFixedThreadPool(2);

        CompletableFuture<String> message = CompletableFuture
                .supplyAsync(() -> {
                    bank.transfer(asan, dana, 400);
                    return asan.getBalance();
                }, pool)
                .thenApply(balance -> "Қалдық: " + balance);

        assertThat(message.join()).isEqualTo("Қалдық: " + 600);
        pool.shutdown();
    }
}