package learn.payflow.wallet;

public class WalletNotFoundException extends RuntimeException {

    public WalletNotFoundException(long id) {
        super("Wallet not found: " + id);
    }
}