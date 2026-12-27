package learn.logs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.err.println("Файл берілмеді");
            return;
        }
        Path file = Path.of(args[0]);
        if (!Files.exists(file)) {
            System.err.println("Файл табылмады " + file);
            return;
        }
        try {
            ParseResult result = new LogReader().read(file);

            LogStats stats = new LogStats();
            Map<Integer, Integer> statusCounts = stats.countByStatus(result.entries());
            List<String> topErrorEndpoints = stats.topErrorEndpoints(result.entries(), 3);
            List<String> slowestEndpoints = stats.slowestEndpoints(result.entries(), 3);

            new ReportPrinter().print(result, statusCounts, topErrorEndpoints, slowestEndpoints);
        } catch (IOException exception) {
            System.err.println(exception);
        }
    }
}
