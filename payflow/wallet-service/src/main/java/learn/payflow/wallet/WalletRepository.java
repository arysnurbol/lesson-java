package learn.payflow.wallet;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.Optional;

@Repository
public class WalletRepository {

    private final JdbcClient jdbcClient;

    public WalletRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public Optional<Wallet> findById(long id) {
        return jdbcClient.sql("SELECT id, currency, balance FROM wallets WHERE id = ?")
                .param(id)
                .query(Wallet.class)
                .optional();
    }

    public void add(long id, BigDecimal amount) {
        int rows = jdbcClient.sql("UPDATE wallets SET balance = balance + ? WHERE id = ?")
                .param(amount)
                .param(id)
                .update();

        if (rows == 0) {
            throw new IllegalArgumentException("Wallet not found: " + id);
        }
    }
}