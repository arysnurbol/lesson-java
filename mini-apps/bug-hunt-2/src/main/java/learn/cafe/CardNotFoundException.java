package learn.cafe;

public class CardNotFoundException extends RuntimeException {

    public CardNotFoundException(long id) {
        super("Card not found: " + id);
    }
}
