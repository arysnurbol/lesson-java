package learn.logs;

import java.util.List;
import java.util.Map;

public class ReportPrinter {

    public void print(
            ParseResult result,
            Map<Integer, Integer> statusCounts,
            List<String> topErrorEndpoints,
            List<String> slowestEndpoints) {
        System.out.println("Дұрыс жолдар: " + result.entries().size());
        System.out.println("Қате жолдар: " + result.brokenLines());

        System.out.println("Статустар:");
        for (Map.Entry<Integer, Integer> entry : statusCounts.entrySet()) {
            System.out.println("  " + entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("Ең көп қате:");
        for (String endpoint : topErrorEndpoints) {
            System.out.println("  " + endpoint);
        }

        System.out.println("Ең баяу:");
        for (String endpoint : slowestEndpoints) {
            System.out.println("  " + endpoint);
        }
    }
}
