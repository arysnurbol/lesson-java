package learn.bank;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AccountTest {

    @Test
    void depositAddsMoney() {
        Account dana = new Account(1, 500);

        dana.deposit(300);

        assertThat(dana.getBalance()).isEqualTo(800);
    }

    @Test
    void withdrawTakesMoney() {
        Account asan = new Account(1, 1000);
        asan.withdraw(300);

        assertThat(asan.getBalance()).isEqualTo(700);
    }
}