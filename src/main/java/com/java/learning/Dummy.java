package com.java.learning;

public class Dummy {
    int x;
    int y;

    public static void main(String[] args) {
        int a=1;
        int b;

        Dummy d1 = new Dummy();  // Initialize the object
        Dummy d2 = d1;
        d2.x = 100;
        System.out.println(a);
    }
}