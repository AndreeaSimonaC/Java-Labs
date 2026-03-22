package Compulsory;

import java.io.IOException;

public class Main {
    public static void main(String[] args) {
        try {
            Catalog catalog = new Catalog("TheCatalog");

            Item book = new Book("Lit1", "Farenheit 451", "C:/Users/andre/Desktop/Fahrenheit 451.jpg");
            book.addProperties("author", "Ray Bradbury");
            book.addProperties("year", 1953);

            Item article = new Article("100", "Java Desktop", "https://docs.oracle.com/javase/8/docs/api/java/awt/Desktop.html");
            catalog.add(book);
            catalog.add(article);
            CatalogUtils.save(catalog, "catalog.txt");
            Catalog loaded = CatalogUtils.load("catalog.txt");
            CatalogUtils.view(loaded.findById("Lit1"));

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}