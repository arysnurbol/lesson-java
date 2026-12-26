package learn.logs;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Path;

public class LogReaderTest {

    @Test
    void readsWholeFile() throws IOException {
        ParseResult result = new LogReader().read(Path.of("data/access.log"));

        assertThat(result.entries()).hasSize(1000);
        assertThat(result.brokenLines()).isEqualTo(5);
    }
}
