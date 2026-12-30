package learn.jdbc;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class WalletRepository {

    public BigDecimal balance(Connection connection, long walletId) throws SQLException {
        String sql = "SELECT balance FROM wallets WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, walletId);

            try (ResultSet result = statement.executeQuery()) {
                result.next();
                return result.getBigDecimal("balance");
            }
        }
    }

    public void add(Connection connection, long walletId, BigDecimal amount) throws SQLException {
        String sql = "UPDATE wallets SET balance = balance + ? WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setBigDecimal(1, amount);
            statement.setLong(2, walletId);
            int rows = statement.executeUpdate();
            if (rows == 0) {
                throw new IllegalArgumentException("Wallet not found: " + walletId);
            }
        }
    }

    public void lock(Connection connection, long walletId) throws SQLException {
        String sql = "SELECT id FROM wallets WHERE id = ? FOR UPDATE";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, walletId);
            statement.executeQuery();
        }
    }
}