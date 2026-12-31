package learn.payflow.wallet;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService) {
        this.walletService = walletService;
    }

    @GetMapping("/wallets/{id}")
    public Wallet getWallet(@PathVariable long id) {
        return walletService.findById(id)
                .orElseThrow(() -> new WalletNotFoundException(id));
    }
}