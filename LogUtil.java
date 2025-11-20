import java.io.FileWriter;
import java.io.PrintWriter;
import java.io.IOException;
import java.util.Date;

public class LogUtil {

    private static final String LOG_FILE = "logs.txt";

    public static void log(String username, String action) {
        PrintWriter pw = null;
        try {
            // FileWriter(path, true) → append mode
            pw = new PrintWriter(new FileWriter(LOG_FILE, true));
            pw.println(new Date().toString() + " - " + username + " - " + action);
        } catch (IOException e) {
            System.out.println("Error writing log: " + e.getMessage());
        } finally {
            if (pw != null) {
                pw.close();
            }
        }
    }
}
