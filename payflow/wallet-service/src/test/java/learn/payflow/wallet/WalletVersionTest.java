package learn.payflow.wallet;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.orm.ObjectOptimisticLockingFailureException;

@SpringBootTest
class WalletVersionTest {

    @Autowired
    private WalletRepository walletRepository;

    @Test
    void oldCopyIsNotSaved() {
        Wallet first = walletRepository.findById(1L).orElseThrow();
        Wallet second = walletRepository.findById(1L).orElseThrow();

        first.add(new BigDecimal("1.00"));
        walletRepository.save(first);

        second.add(new BigDecimal("1.00"));
        assertThatThrownBy(() -> walletRepository.save(second))
                .isInstanceOf(ObjectOptimisticLockingFailureException.class);
    }
}