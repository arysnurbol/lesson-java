package learn.jdbc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import org.junit.jupiter.api.Test;

class TransferServiceTest {

    @Test
    void moneyIsNotLostWhenTransferFails() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/payflow";

        try (Connection connection = DriverManager.getConnection(url, "payflow", "payflow")) {
            WalletRepository walletRepository = new WalletRepository();
            BigDecimal before = walletRepository.balance(connection, 1);

            assertThatThrownBy(() ->
                    new TransferService().transfer(connection, 1, 999, new BigDecimal("100.00")))
                    .isInstanceOf(IllegalArgumentException.class);

            BigDecimal after = walletRepository.balance(connection, 1);
            assertThat(after).isEqualTo(before);
        }
    }

    @Test
    void transferFailsWhenNotEnoughMoney() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/payflow";

        try (Connection connection = DriverManager.getConnection(url, "payflow", "payflow")) {
            WalletRepository walletRepository = new WalletRepository();
            BigDecimal before = walletRepository.balance(connection, 1);

            assertThatThrownBy(() ->
                    new TransferService().transfer(connection, 1, 3, new BigDecimal("1000000.00")))
                    .isInstanceOf(IllegalStateException.class)
                    .hasMessage("Not enough money");

            assertThat(walletRepository.balance(connection, 1)).isEqualTo(before);
        }
    }

    @Test
    void successfulTransferIsSaved() throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/payflow";

        try (Connection connection = DriverManager.getConnection(url, "payflow", "payflow")) {
            TransferRepository transferRepository = new TransferRepository();
            long before = transferRepository.count(connection);

            new TransferService().transfer(connection, 1, 3, new BigDecimal("1.00"));

            assertThat(transferRepository.count(connection)).isEqualTo(before + 1);
        }
    }

    @Test
    void manyTransfersAtOnce() throws Exception {
        String url = "jdbc:postgresql://localhost:5432/payflow";
        BigDecimal before = total(url);
        ExecutorService pool = Executors.newFixedThreadPool(10);
        List<Future<?>> futures = new ArrayList<>();

        for (int i = 0; i < 100; i++) {
            long from = i % 2 == 0 ? 1 : 3;
            long to = i % 2 == 0 ? 3 : 1;

            futures.add(pool.submit(() -> {
                try (Connection connection = DriverManager.getConnection(url, "payflow", "payflow")) {
                    new TransferService().transfer(connection, from, to, new BigDecimal("1.00"));
                }
                return null;
            }));
        }
        pool.shutdown();

        for (Future<?> future : futures) {
            future.get();
        }
        assertThat(total(url)).isEqualTo(before);
    }

    private BigDecimal total(String url) throws SQLException {
        try (Connection connection = DriverManager.getConnection(url, "payflow", "payflow")) {
            WalletRepository walletRepository = new WalletRepository();
            return walletRepository.balance(connection, 1).add(walletRepository.balance(connection, 3));
        }
    }
}