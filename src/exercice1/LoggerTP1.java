package exercice1;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggerTP1 {
    private static final String FILE_NAME = "tp1_error.log";

    public static void logError(String message) {
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String fullMessage = timestamp + " - " + message + "\n";

        try (FileWriter writer = new FileWriter(FILE_NAME, true)) {
            writer.write(fullMessage);
        } catch (IOException e) {
            System.err.println("Impossible d'écrire dans le journal TP1 : " + e.getMessage());
        }
    }
}