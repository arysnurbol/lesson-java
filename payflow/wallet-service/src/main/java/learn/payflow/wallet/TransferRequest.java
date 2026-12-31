package learn.payflow.wallet;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

public record TransferRequest(long fromWalletId, long toWalletId, @Positive @NotNull BigDecimal amount) {
}
