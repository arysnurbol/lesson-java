package learn.logs;

import java.util.List;

public record ParseResult(List<LogEntry> entries, int brokenLines) {
}
