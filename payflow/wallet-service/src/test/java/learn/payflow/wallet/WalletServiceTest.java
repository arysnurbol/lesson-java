package learn.payflow.wallet;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

@SpringBootTest
class WalletServiceTest {

    @Autowired
    private WalletService walletService;

    @Test
    void noMoneyIsLostWhenManyTransfersAtOnce() {
        BigDecimal before = walletService.findById(1).orElseThrow().getBalance();
        TransferRequest request = new TransferRequest(1, 3, new BigDecimal("1.00"));

        try (ExecutorService executor = Executors.newFixedThreadPool(10)) {
            for (int i = 0; i < 100; i++) {
                executor.submit(() -> walletService.transfer(request));
            }
        }

        BigDecimal after = walletService.findById(1).orElseThrow().getBalance();
        assertThat(after).isEqualTo(before.subtract(new BigDecimal("100.00")));
    }

    @Test
    void transfersInBothDirectionsDoNotBlockEachOther() throws Exception {
        BigDecimal before = walletService.findById(1).orElseThrow().getBalance();
        TransferRequest there = new TransferRequest(1, 3, new BigDecimal("1.00"));
        TransferRequest back = new TransferRequest(3, 1, new BigDecimal("1.00"));
        List<Future<?>> futures = new ArrayList<>();

        try (ExecutorService executor = Executors.newFixedThreadPool(10)) {
            for (int i = 0; i < 50; i++) {
                futures.add(executor.submit(() -> walletService.transfer(there)));
                futures.add(executor.submit(() -> walletService.transfer(back)));
            }
        }

        for (Future<?> future : futures) {
            future.get();
        }

        BigDecimal after = walletService.findById(1).orElseThrow().getBalance();
        assertThat(after).isEqualTo(before);
    }

    @Test
    void severalTransfersInOneCall() {
        BigDecimal before = walletService.findById(1).orElseThrow().getBalance();
        TransferRequest first = new TransferRequest(1, 3, new BigDecimal("10.00"));
        TransferRequest second = new TransferRequest(1, 3, new BigDecimal("20.00"));

        walletService.transferAll(List.of(first, second));

        BigDecimal after = walletService.findById(1).orElseThrow().getBalance();
        assertThat(after).isEqualTo(before.subtract(new BigDecimal("30.00")));
    }
}