package learn.logs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class LogReader {

    private final LogParser parser = new LogParser();

    public ParseResult read(Path file) throws IOException {
        List<LogEntry> entries = new ArrayList<>();
        int brokenLines = 0;

        for (String line : Files.readAllLines(file)) {
            Optional<LogEntry> entry = parser.parse(line);
            if (entry.isPresent()) {
                entries.add(entry.get());
            } else {
                brokenLines++;
            }
        }

        return new ParseResult(entries, brokenLines);
    }
}
