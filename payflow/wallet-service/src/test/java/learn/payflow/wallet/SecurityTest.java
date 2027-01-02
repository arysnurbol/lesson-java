package learn.payflow.wallet;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.assertj.MockMvcTester;

@SpringBootTest
@AutoConfigureMockMvc
class SecurityTest {

    @Autowired
    private MockMvcTester mvc;

    @Test
    void helloIsOpen() {
        assertThat(mvc.get().uri("/hello")).hasStatus(200);
    }

    @Test
    void walletNeedsLogin() {
        assertThat(mvc.get().uri("/wallets/1")).hasStatus(401);
    }
}