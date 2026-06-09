package org.example;

public class Main {
    public static void main(String[] args) {
//        Singleton obj = Singleton.getInstance();
//        Singleton obj1 = Singleton.getInstance();
//
//        LazySingleton obj2 = LazySingleton.getInstance();
//        LazySingleton obj3 = LazySingleton.getInstance();
//
        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                LazySingleton obj = LazySingleton.getInstance();
            }
        });
        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                LazySingleton obj = LazySingleton.getInstance();
            }
        });
        t1.start();
        t2.start();


//        try {
//            StaticBlockSingleton singleton = StaticBlockSingleton.getInstance();
//        } catch (Exception e) {
//            System.out.println("Caught exception: " + e.getMessage());
//        }
    }
}

