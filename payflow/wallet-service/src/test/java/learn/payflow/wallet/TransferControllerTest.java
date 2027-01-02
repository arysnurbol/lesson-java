package learn.payflow.wallet;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser
@Transactional
class TransferControllerTest {

    @Autowired
    private MockMvcTester mvc;

    @Autowired
    private WalletRepository walletRepository;

    @Test
    void transferMovesMoney() {
        BigDecimal before = walletRepository.findById(3L).orElseThrow().getBalance();

        assertThat(mvc.post().uri("/transfers")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"fromWalletId": 1, "toWalletId": 3, "amount": 100.00}
                        """)).hasStatus(200);

        BigDecimal after = walletRepository.findById(3L).orElseThrow().getBalance();
        assertThat(after).isEqualTo(before.add(new BigDecimal("100.00")));
    }

    @Test
    void negativeAmountGives400() {
        assertThat(mvc.post().uri("/transfers")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"fromWalletId": 1, "toWalletId": 3, "amount": -100.00}
                        """)).hasStatus(400).bodyJson()
                .extractingPath("$.detail").isEqualTo("amount must be greater than 0");
    }

    @Test
    void missingAmountGives400() {
        assertThat(mvc.post().uri("/transfers")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"fromWalletId": 1, "toWalletId": 3}
                                                """)).hasStatus(400).bodyJson()
                .extractingPath("$.detail").isEqualTo("amount must not be null");
    }

    @Test
    void transferFromMissingWalletGives404() {
        assertThat(mvc.post().uri("/transfers")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"fromWalletId": 999, "toWalletId": 3, "amount": 100.00}
                        """)).hasStatus(HttpStatus.NOT_FOUND);
    }

    @Test
    void transferToMissingWalletGives404() {
        assertThat(mvc.post().uri("/transfers")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"fromWalletId": 1, "toWalletId": 999, "amount": 100.00}
                        """)).hasStatus(HttpStatus.NOT_FOUND)
                .bodyJson()
                .extractingPath("$.detail").isEqualTo("Wallet not found: 999");
    }

    @Test
    void notEnoughMoneyGives409() {
        assertThat(mvc.post().uri("/transfers")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"fromWalletId": 1, "toWalletId": 3, "amount": 1000000.00}
                                                """)).hasStatus(HttpStatus.CONFLICT)
                .bodyJson()
                .extractingPath("$.detail").isEqualTo("Not enough money");
    }
}