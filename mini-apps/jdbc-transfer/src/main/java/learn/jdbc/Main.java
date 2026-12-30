package learn.jdbc;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) throws SQLException {
        String url = "jdbc:postgresql://localhost:5432/payflow";

        try (Connection connection = DriverManager.getConnection(url, "payflow", "payflow");
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery("select 2 + 3")) {

            result.next();
            System.out.println(result.getInt(1));
            WalletRepository walletRepository = new WalletRepository();
            System.out.println(walletRepository.balance(connection, 5));

            new TransferService().transfer(connection, 1, 3, new BigDecimal("100.00"));
            System.out.println(walletRepository.balance(connection, 1));
            System.out.println(walletRepository.balance(connection, 3));
        }
    }
}