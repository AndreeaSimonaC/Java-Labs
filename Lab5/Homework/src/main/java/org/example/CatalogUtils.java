package org.example;

import java.awt.*;
import java.io.*;
import java.net.URI;

public class CatalogUtils {
    public static void save(Catalog catalog, String path) throws IOException {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(catalog);
        }
    }
    public static Catalog load(String path) throws CatalogExceptions {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path))) {
            return (Catalog) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new CatalogExceptions(e);
        }
    }
    public static void view(Item item) throws Exception {
        Desktop desktop = Desktop.getDesktop();
        String location = item.getLocation();
        if(location.startsWith("http")) {
            desktop.browse(new URI(location));
        } else {
            desktop.open(new File(location));
        }
    }
}
