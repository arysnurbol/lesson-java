package learn.logs;

import java.time.Instant;

public record LogEntry(Instant time, int status, int durationMs, String path, String method) { }