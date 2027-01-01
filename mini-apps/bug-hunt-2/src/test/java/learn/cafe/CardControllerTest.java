package learn.cafe;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootTest
@AutoConfigureMockMvc
class CardControllerTest {

    @Autowired
    private MockMvcTester mvc;

    @Autowired
    private CardRepository cardRepository;
    @Autowired
    private CardService cardService;

    @Test
    void purchaseOnMissingCardGives404() {
        assertThat(mvc.post().uri("/cards/999/purchases?points=10"))
                .hasStatus(404);
    }

    @Test
    void missingCardGives404() {
        assertThat(mvc.get().uri("/cards/999")).hasStatus(HttpStatus.NOT_FOUND);
    }

    @Test
    void samePhoneGives409() {
        assertThat(mvc.post().uri("/cards")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {"owner": "Асан", "phone": "+77010000001"}
                """)).hasStatus(HttpStatus.CONFLICT).bodyJson()
                .extractingPath("$.detail").isEqualTo("Phone is already registered");
    }

    @Test
    void ownerWithApostropheIsFound() {
        assertThat(mvc.get().uri("/cards?owner={owner}", "O'Neil"))
                .hasStatus(HttpStatus.OK).bodyJson()
                .extractingPath("$[0].owner").isEqualTo("O'Neil");
    }

    @Test
    void pointsAreNotLostWhenGiftFails() {
        assertThat(mvc.post().uri("/gifts")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"fromCardId": 2, "toCardId": 999, "points": 100}
                    """)).hasStatus(404);

        assertThat(cardRepository.findById(2).orElseThrow().points()).isEqualTo(300);
    }

    @Test
    void reportShowsCardWithoutPurchases() {
        assertThat(cardRepository.report()).contains(new ReportRow("Болат", 0));
    }

    @Test
    void noPointsAreLostWhenManyPurchasesAtOnce() {
        try (ExecutorService executor = Executors.newFixedThreadPool(10)) {
            for (int i = 0; i < 100; i++) {
                executor.submit(() -> cardService.purchase(1, 10));
            }
        }

        assertThat(cardRepository.findById(1).orElseThrow().points()).isEqualTo(1500);
    }
}