package learn.logs;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

/** Proves that the workspace works. Delete it once you have your first real test. */
class SetupTest {
    @Test
    void runsOnJava21() {
        assertThat(Runtime.version().feature()).isEqualTo(21);
    }
}
