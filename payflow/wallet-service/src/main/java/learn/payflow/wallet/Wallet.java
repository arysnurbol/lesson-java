package learn.payflow.wallet;

import java.math.BigDecimal;

public record Wallet(long id, String currency, BigDecimal balance) {
}