package learn.payflow.wallet;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.MediaType;

import java.util.Base64;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class LoginTest {

    @Autowired
    private MockMvcTester mvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @BeforeEach
    void addUser() {
        userRepository.save(new AppUser("dana-test", passwordEncoder.encode("dana123"), "USER"));
    }

    @Test
    void rightPasswordOpensWallet() {
        assertThat(mvc.get().uri("/wallets/1").with(httpBasic("dana-test", "dana123")))
                .hasStatus(200);
    }

    @Test
    void wrongPasswordIsRejected() {
        assertThat(mvc.get().uri("/wallets/1").with(httpBasic("dana-test", "dana124")))
                .hasStatus(401);
    }

    @Test
    void loginWithRightPasswordGives200() {
        assertThat(mvc.post().uri("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username": "dana-test", "password": "dana123"}
                        """)).hasStatus(200).bodyText().startsWith("eyJ");
    }

    @Test
    void loginWithWrongPasswordGives401() {
        assertThat(mvc.post().uri("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username": "dana-test", "password": "dana124"}
                        """)).hasStatus(401);
    }

    @Test
    void tokenContainsUsername() throws Exception {
        String token = getToken();

        String middle = token.split("\\.")[1];
        String text = new String(Base64.getUrlDecoder().decode(middle));
        System.out.println(text);

        assertThat(text).contains("dana-test");
    }

    @Test
    void tokenOpensWallet() throws Exception {
        assertThat(mvc.get().uri("/wallets/1")
                .header("Authorization", "Bearer " + getToken()))
                .hasStatus(200);
    }

    @Test
    void changedTokenIsRejected() throws Exception {
        assertThat(mvc.get().uri("/wallets/1")
                .header("Authorization", "Bearer " + getToken() + "x"))
                .hasStatus(401);
    }

    private String getToken() throws Exception {
        return mvc.post().uri("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username": "dana-test", "password": "dana123"}
                        """).exchange().getResponse().getContentAsString();
    }
}