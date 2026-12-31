package learn.payflow.wallet;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class WalletService {

    private final WalletRepository walletRepository;

    public WalletService(WalletRepository walletRepository) {
        this.walletRepository = walletRepository;
    }

    public Optional<Wallet> findById(long id) {
        return walletRepository.findById(id);
    }

    @Transactional
    public void transfer(TransferRequest request) {
        Wallet from = walletRepository.findById(request.fromWalletId())
                .orElseThrow(() -> new WalletNotFoundException(request.fromWalletId()));

        if (from.balance().compareTo(request.amount()) < 0) {
            throw new NotEnoughMoneyException();
        }

        walletRepository.add(request.fromWalletId(), request.amount().negate());
        walletRepository.add(request.toWalletId(), request.amount());
    }
}