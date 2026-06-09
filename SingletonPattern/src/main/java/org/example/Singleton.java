package org.example;

public class Singleton {

    private static final Singleton obj = new Singleton();

    private Singleton() {
        System.out.println("Instance created");
    }

    public static Singleton getInstance() {
        return obj;
    }
}

/*
1. Static Instance Declaration
2. Private Constructor
3. Getting Instance

Issue: Eagerly Instantiation
*/