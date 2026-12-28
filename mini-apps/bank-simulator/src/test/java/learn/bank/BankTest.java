package learn.bank;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class BankTest {

    @Test
    void transferMovesMoney() {
        Bank bank = new Bank();
        Account asan = new Account(1000);
        Account dana = new Account(500);

        bank.transfer(asan, dana, 300);

        assertThat(asan.getBalance()).isEqualTo(700);
        assertThat(dana.getBalance()).isEqualTo(800);
    }

    @Test
    void rejectsAmountBelowOne() {
        Bank bank = new Bank();
        Account asan = new Account(1000);
        Account dana = new Account(500);

        assertThatThrownBy(() -> bank.transfer(asan, dana, 0))
                .isInstanceOf(IllegalArgumentException.class);

        assertThatThrownBy(() -> bank.transfer(asan, dana, -200))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejectsTransferBiggerThanBalance() {
        Bank bank = new Bank();
        Account asan = new Account(1000);
        Account dana = new Account(500);

        assertThatThrownBy(() -> bank.transfer(asan, dana, 1500))
                .isInstanceOf(IllegalStateException.class);

        assertThat(asan.getBalance()).isEqualTo(1000);
        assertThat(dana.getBalance()).isEqualTo(500);
    }
}