package util;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import java.time.LocalDateTime;

//clasa pentru afisarea modificarilor din baza de date intr-un fisier extern
public class AuditLogger {

    //fisierul pentru audit
    private static final String AUDIT_FILE = "audit-log.txt";

    //metoda pentru logarea actiunilor
    public static void log(String action, String entity) {
        //mesajul complet
        String message = "[" + LocalDateTime.now() + "] " + action + " on entity " + entity;

        //afisare in consola
        System.out.println(message);
        //scriere in fisier
        try (PrintWriter writer = new PrintWriter(new FileWriter(AUDIT_FILE,true))) {
            writer.println(message);
        } catch (IOException e) {
            System.out.println("Error writing audit log.");
            e.printStackTrace();
        }
    }
}