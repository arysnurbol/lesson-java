package learn.logs;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Path;
import java.util.Map;

public class LogStatsTest {

    @Test
    void countsByStatus() throws IOException {
        ParseResult result = new LogReader().read(Path.of("data/access.log"));

        Map<Integer, Integer> counts = new LogStats().countByStatus(result.entries());
        assertThat(counts)
                .containsEntry(200, 773)
                .containsEntry(201, 166)
                .containsEntry(404, 12)
                .containsEntry(500, 13);
    }
}
