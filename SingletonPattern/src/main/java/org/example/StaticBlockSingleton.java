package org.example;

public class StaticBlockSingleton {

    private static final StaticBlockSingleton obj;

    private StaticBlockSingleton() {
        System.out.println("Instance created");
    }

    static {
        try {
            obj = new StaticBlockSingleton();
        } catch (Exception e) {
            throw new RuntimeException("Exception in singleton instance");
        }
    }

    public static StaticBlockSingleton getInstance() {
        return obj;
    }
}
