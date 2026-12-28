package learn.bank;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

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
}