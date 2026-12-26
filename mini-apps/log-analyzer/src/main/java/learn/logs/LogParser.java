package learn.logs;

import java.time.Instant;
import java.time.format.DateTimeParseException;
import java.util.Optional;

public class LogParser {

    public Optional<LogEntry> parse(String line) {
        String[] parts = line.split(" ");
        if (parts.length != 5) {
            return Optional.empty();
        }

        try {
            Instant time = Instant.parse(parts[0]);
            String method = parts[1];
            String path = parts[2];
            int status = Integer.parseInt(parts[3]);
            int durationMs = Integer.parseInt(parts[4].replace("ms", ""));

            return Optional.of(new LogEntry(time, status, durationMs, path, method));
        } catch (DateTimeParseException | NumberFormatException e) {
            return Optional.empty();
        }
    }
}
