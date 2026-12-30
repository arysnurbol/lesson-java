package learn.jdbc;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;

public class TransferService {

    private final WalletRepository walletRepository = new WalletRepository();
    private final TransferRepository transferRepository = new TransferRepository();

    public void transfer(Connection connection, long from, long to, BigDecimal amount) throws SQLException {
        connection.setAutoCommit(false);
        try {
            walletRepository.lock(connection, Math.max(from, to));
            walletRepository.lock(connection, Math.min(from, to));
            BigDecimal balance = walletRepository.balance(connection, from);
            if (balance.compareTo(amount) < 0) {
                throw new IllegalStateException("Not enough money");
            }


            walletRepository.add(connection, from, amount.negate());
            walletRepository.add(connection, to, amount);
            transferRepository.save(connection, from, to, amount);
            connection.commit();
        } catch (Exception e) {
            connection.rollback();
            throw e;
        } finally {
            connection.setAutoCommit(true);
        }
    }
}