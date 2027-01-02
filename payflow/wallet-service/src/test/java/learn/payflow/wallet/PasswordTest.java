package learn.payflow.wallet;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

class PasswordTest {

    private final PasswordEncoder encoder = new BCryptPasswordEncoder();

    @Test
    void passwordIsStoredAsHash() {
        String first = encoder.encode("dana123");
        String second = encoder.encode("dana123");

        System.out.println(first);
        System.out.println(second);

        assertThat(encoder.matches("dana123", first)).isEqualTo(true);
        assertThat(encoder.matches("dana124", first)).isEqualTo(false);
    }
}