package learn.logs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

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
            System.out.println("Дұрыс жолдар: " + result.entries().size());
            System.out.println("Қате жолдар: " + result.brokenLines());
        } catch (IOException exception) {
            System.err.println(exception);
        }
    }
}
