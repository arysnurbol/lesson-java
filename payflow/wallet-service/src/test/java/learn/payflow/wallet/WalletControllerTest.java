package learn.payflow.wallet;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@SpringBootTest
@AutoConfigureMockMvc
@WithMockUser
class WalletControllerTest {

    @Autowired
    private MockMvcTester mvc;

    @Test
    void existingWalletGives200() {
        assertThat(mvc.get().uri("/wallets/1")).hasStatus(200);
    }

    @Test
    void missingWalletGives404() {
        assertThat(mvc.get().uri("/wallets/5000")).hasStatus(404).bodyJson()
                .extractingPath("$.detail").isEqualTo("Wallet not found: 5000");
    }

    @Test
    void wrongIdGives400() {
        assertThat(mvc.get().uri("/wallets/abc")).hasStatus(400).bodyJson()
                .extractingPath("$.detail").isEqualTo("Failed to convert 'id' with value: 'abc'");
    }
}