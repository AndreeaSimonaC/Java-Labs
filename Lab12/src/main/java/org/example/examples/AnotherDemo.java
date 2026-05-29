package org.example.examples;

import org.example.annotations.RunMe;

public class AnotherDemo {

    @RunMe
    public void test() {
        System.out.println("Test method executed");
    }

    public int sum(int a, int b) {
        return a + b;
    }
}