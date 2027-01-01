package learn.cafe;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CardService {

    private final CardRepository cardRepository;

    public CardService(CardRepository cardRepository) {
        this.cardRepository = cardRepository;
    }

    public Optional<Card> findById(long id) {
        return cardRepository.findById(id);
    }

    public List<Card> findByOwner(String owner) {
        return cardRepository.findByOwner(owner);
    }

    public void create(NewCard card) {
        cardRepository.create(card);
    }

    @Transactional
    public void purchase(long id, int points) {

        cardRepository.addPoints(id, points);
        cardRepository.savePurchase(id, points);
    }

    @Transactional
    public void gift(Gift gift) {
        cardRepository.addPoints(gift.fromCardId(), -gift.points());
        cardRepository.addPoints(gift.toCardId(), gift.points());
    }

    public List<ReportRow> report() {
        return cardRepository.report();
    }
}
