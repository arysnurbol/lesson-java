package learn.logs;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;

public class LogStats {
    public Map<Integer, Integer> countByStatus(List<LogEntry> entries) {
        Map<Integer, Integer> counts = new TreeMap<>();
        for (LogEntry entry : entries) {
            counts.merge(entry.status(), 1, Integer::sum);
        }

        return counts;
    }

    public Map<String, Integer> countErrorsByEndpoint(List<LogEntry> entries) {
        Map<String, Integer> counts = new TreeMap<>();
        for (LogEntry entry : entries) {
            if (entry.status() >= 400) {
                counts.merge(entry.method() + " " + entry.path(), 1 , Integer::sum);
            }
        }

        return counts;
    }

    public List<String> topErrorEndpoints(List<LogEntry> entries, int limit) {

        return countErrorsByEndpoint(entries)
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(limit)
                .map(Map.Entry::getKey)
                .toList();
    }

    public List<String> slowestEndpoints(List<LogEntry> entries, int limit) {
        Map<String, Double> averages = entries.stream()
                .collect(Collectors.groupingBy(
                        entry -> entry.method() + " " + entry.path(),
                                Collectors.averagingInt(LogEntry::durationMs)));

        return averages
                .entrySet()
                .stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(limit)
                .map(Map.Entry::getKey)
                .toList();
    }
}
