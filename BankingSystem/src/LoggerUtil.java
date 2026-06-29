import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class LoggerUtil {
    public static void logError(String message) {
        try (FileWriter fw = new FileWriter("error_log.txt", true)) {
            fw.write(LocalDateTime.now() + " ERROR: " + message + "\n");
        } catch (IOException e) {
            System.out.println("Failed to write log: " + e.getMessage());
        }
    }
}
