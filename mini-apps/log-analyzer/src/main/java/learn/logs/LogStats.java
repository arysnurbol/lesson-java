package learn.logs;

import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class LogStats {
    public Map<Integer, Integer> countByStatus(List<LogEntry> entries) {
        Map<Integer, Integer> counts = new TreeMap<>();
        for (LogEntry entry : entries) {
            counts.merge(entry.status(), 1, Integer::sum);
        }

        return counts;
    }
}
