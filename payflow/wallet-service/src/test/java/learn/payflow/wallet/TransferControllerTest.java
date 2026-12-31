package learn.payflow.wallet;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class TransferControllerTest {

    @Autowired
    private MockMvcTester mvc;

    @Autowired
    private WalletRepository walletRepository;

    @Test
    void transferMovesMoney() {
        BigDecimal before = walletRepository.findById(3).orElseThrow().balance();

        assertThat(mvc.post().uri("/transfers")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"fromWalletId": 1, "toWalletId": 3, "amount": 100.00}
                        """)).hasStatus(200);

        BigDecimal after = walletRepository.findById(3).orElseThrow().balance();
        assertThat(after).isEqualTo(before.add(new BigDecimal("100.00")));
    }
}