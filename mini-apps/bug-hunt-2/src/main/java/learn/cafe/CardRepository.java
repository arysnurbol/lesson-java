package learn.cafe;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

@Repository
public class CardRepository {

    private final JdbcClient jdbcClient;

    public CardRepository(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    public Optional<Card> findById(long id) {
        return jdbcClient.sql("SELECT id, owner, phone, points FROM cards WHERE id = ?")
                .param(id)
                .query(Card.class)
                .optional();
    }

    public List<Card> findByOwner(String owner) {
        return jdbcClient.sql("SELECT id, owner, phone, points FROM cards WHERE owner = ?")
                .param(owner)
                .query(Card.class)
                .list();
    }

    public void create(NewCard card) {
        jdbcClient.sql("INSERT INTO cards (owner, phone, points) VALUES (?, ?, 0)")
                .param(card.owner())
                .param(card.phone())
                .update();
    }

    public void savePurchase(long cardId, int points) {
        jdbcClient.sql("INSERT INTO purchases (card_id, points) VALUES (?, ?)")
                .param(cardId)
                .param(points)
                .update();
    }

    public void addPoints(long id, int points) {
        int rows = jdbcClient.sql("UPDATE cards SET points = points + ? WHERE id = ?")
                .param(points)
                .param(id)
                .update();

        if (rows == 0) {
            throw new CardNotFoundException(id);
        }
    }

    public List<ReportRow> report() {
        return jdbcClient.sql("""
                        SELECT c.owner, count(p.id) AS purchases
                        FROM cards c
                        LEFT JOIN purchases p ON p.card_id = c.id
                        GROUP BY c.id, c.owner
                        ORDER BY c.id
                        """)
                .query(ReportRow.class)
                .list();
    }
}
