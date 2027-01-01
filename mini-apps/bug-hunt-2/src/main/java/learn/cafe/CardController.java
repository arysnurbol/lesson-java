package learn.cafe;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CardController {

    private final CardService cardService;

    public CardController(CardService cardService) {
        this.cardService = cardService;
    }

    @GetMapping("/cards/{id}")
    public Card getCard(@PathVariable long id) {
        return cardService.findById(id).orElseThrow(() -> new CardNotFoundException(id));
    }

    @GetMapping("/cards")
    public List<Card> search(@RequestParam String owner) {
        return cardService.findByOwner(owner);
    }

    @PostMapping("/cards")
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@RequestBody NewCard card) {
        cardService.create(card);
    }

    @PostMapping("/cards/{id}/purchases")
    public void purchase(@PathVariable long id, @RequestParam int points) {
        cardService.purchase(id, points);
    }

    @PostMapping("/gifts")
    public void gift(@RequestBody Gift gift) {
        cardService.gift(gift);
    }

    @GetMapping("/report")
    public List<ReportRow> report() {
        return cardService.report();
    }
}
