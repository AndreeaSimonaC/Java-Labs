package org.example.examples;

import org.example.annotations.RunMe;

public class DemoClass {

    @RunMe
    public void hello() {
        System.out.println("Hello from hello()");
    }

    @RunMe
    public void printNumber(int x) {
        System.out.println("Number = " + x);
    }

    public void ignoredMethod(String s) {
        System.out.println(s);
    }
}