package learn.logs;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

public class LogParserTest {
    private final LogParser parser = new LogParser();

    @Test
    void parsesValidLine() {
        String line = "2026-12-26T09:00:03Z POST /api/payments 201 54ms";

//        LogEntry entry = parser.parse(line);
        LogEntry entry = parser.parse(line).orElseThrow();

        assertThat(entry.method()).isEqualTo("POST");
        assertThat(entry.path()).isEqualTo("/api/payments");
        assertThat(entry.status()).isEqualTo(201);
        assertThat(entry.durationMs()).isEqualTo(54);
    }

    @Test
    void emptyLine() {
        parser.parse("");
    }

    @Test
    void cutOffLine() {
        parser.parse("2026-12-26T09:");
    }

    @Test
    void statusIsNotANumber() {
        parser.parse("2026-12-26T10:00:00Z GET /api/wallets abc 35ms");
    }
}
