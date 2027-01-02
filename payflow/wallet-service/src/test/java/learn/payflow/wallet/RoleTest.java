package learn.payflow.wallet;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.web.servlet.assertj.MockMvcTester;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class RoleTest {

    @Autowired
    private MockMvcTester mvc;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Test
    void userCannotSeeCustomers() throws Exception {
        assertThat(mvc.get().uri("/customers")
                .header("Authorization", "Bearer " + tokenFor("USER")))
                .hasStatus(403);
    }

    @Test
    void adminSeesCustomers() throws Exception {
        assertThat(mvc.get().uri("/customers")
                .header("Authorization", "Bearer " + tokenFor("ADMIN")))
                .hasStatus(200);
    }

    private String tokenFor(String role) throws Exception {
        userRepository.save(new AppUser("role-test", passwordEncoder.encode("pass123"), role));
        return mvc.post().uri("/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username": "role-test", "password": "pass123"}
                        """).exchange().getResponse().getContentAsString();
    }
}