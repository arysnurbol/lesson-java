package learn.logs;

import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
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

    @Test
    void countsErrorsByEndpoint() throws IOException {
        ParseResult result = new LogReader().read(Path.of("data/access.log"));

        Map<String, Integer> errors = new LogStats().countErrorsByEndpoint(result.entries());

        assertThat(errors)
                .containsEntry("POST /api/payments", 27)
                .containsEntry("POST /api/login", 15)
                .containsEntry("GET /api/payments", 10)
                .doesNotContainKey("GET /api/health");
    }


    @Test
    void findsTopErrorEndpoints() throws IOException {
        ParseResult result = new LogReader().read(Path.of("data/access.log"));

        List<String> top = new LogStats().topErrorEndpoints(result.entries(), 3);

        assertThat(top).containsExactly("POST /api/payments", "POST /api/login", "GET /api/payments");
    }

    @Test
    void findsSlowestEndpoints() throws IOException {
        ParseResult result = new LogReader().read(Path.of("data/access.log"));

        List<String> top = new LogStats().slowestEndpoints(result.entries(), 3);

        assertThat(top).containsExactly("GET /api/reports", "POST /api/payments", "POST /api/login");
    }
}
