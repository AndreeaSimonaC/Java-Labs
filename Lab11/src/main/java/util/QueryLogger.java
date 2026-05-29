package util;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

//clasa pentru logarea queryurilor
public class QueryLogger {
    //fisierul de log
    private static final String LOG_FILE = "query-log.txt";
    //metoda pentru logarea mesajelor
    public static void log(String query, long executionTime) {
        //mesajul complet
        String message = "[" + LocalDateTime.now() + "] " + "QUERY: " + query + " | Execution time: " + executionTime + " ms";
        //afisare in consola
        System.out.println(message);
        //scriere in fisier
        try (PrintWriter writer = new PrintWriter(new FileWriter(LOG_FILE,true))) {
            writer.println(message);
        } catch (IOException e) {
            System.out.println("Error writing query log.");
            e.printStackTrace();
        }
    }
}