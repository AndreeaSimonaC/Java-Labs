package org.example.examples;

import org.example.explorer.ClassExplorer;

public class Main {

    public static void main(String[] args) {
        String folder = "out/production/Lab12/org/example/examples";
        String packageName ="org.example.examples";
        ClassExplorer.explore(folder, packageName);
    }
}