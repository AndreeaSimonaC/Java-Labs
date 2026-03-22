package org.example;

public class CatalogExceptions extends Exception {
    public CatalogExceptions(String message) {
        super(message);
    }
    public CatalogExceptions(Exception e) {
        super("Invalid catalog file: ", e);
    }
}
