package learn.jdbc;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransferRepository {

    public void save(Connection connection, long from, long to, BigDecimal amount) throws SQLException {
        String sql = """
                INSERT INTO transfers (from_wallet_id, to_wallet_id, amount, status)
                VALUES (?, ?, ?, 'COMPLETED')
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, from);
            statement.setLong(2, to);
            statement.setBigDecimal(3, amount);
            statement.executeUpdate();
        }
    }


    public long count(Connection connection) throws SQLException {
        try (PreparedStatement statement = connection.prepareStatement("SELECT count(*) FROM transfers");
             ResultSet result = statement.executeQuery()) {
            result.next();
            return result.getLong(1);
        }
    }
}