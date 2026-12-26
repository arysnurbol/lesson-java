package learn.logs;

import java.time.Instant;

public class LogParser {

    public LogEntry parse(String line) {
        String[] parts = line.split(" ");
        Instant time = Instant.parse(parts[0]);
        String method = parts[1];
        String path = parts[2];
        int status = Integer.parseInt(parts[3]);
        int durationMs = Integer.parseInt(parts[4].replace("ms", ""));


        return new LogEntry(time, status, durationMs, path, method);
    }
}
