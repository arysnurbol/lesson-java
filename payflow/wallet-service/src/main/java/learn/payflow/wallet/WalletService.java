package learn.payflow.wallet;

import java.util.List;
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
        walletRepository.findByIdForUpdate(Math.min(request.fromWalletId(), request.toWalletId()));
        walletRepository.findByIdForUpdate(Math.max(request.fromWalletId(), request.toWalletId()));

        Wallet from = walletRepository.findById(request.fromWalletId())
                .orElseThrow(() -> new WalletNotFoundException(request.fromWalletId()));

        if (from.getBalance().compareTo(request.amount()) < 0) {
            throw new NotEnoughMoneyException();
        }

        Wallet to = walletRepository.findById(request.toWalletId())
        .orElseThrow(() -> new WalletNotFoundException(request.toWalletId()));

        from.add(request.amount().negate());
        to.add(request.amount());
    }

    @Transactional
    public void transferAll(List<TransferRequest> requests) {
    for (TransferRequest request : requests) {
        transfer(request);
    }
}
}