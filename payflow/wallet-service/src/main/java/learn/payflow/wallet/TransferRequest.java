package learn.payflow.wallet;

import java.math.BigDecimal;

public record TransferRequest(long fromWalletId, long toWalletId, BigDecimal amount) {
}
