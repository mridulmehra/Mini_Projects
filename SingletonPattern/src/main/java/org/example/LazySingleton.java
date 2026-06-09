package org.example;

// Lazy Instantiation
public class LazySingleton {
    private static LazySingleton obj;

    private LazySingleton() {
        System.out.println("Instance created");
    }

    public static synchronized LazySingleton getInstance(){
        if(obj == null){
            obj = new LazySingleton();
        }
        return obj;
    }


//     DoubleChecked Locking
    public static synchronized LazySingleton getInstance() {
        if (obj == null) {
            synchronized (LazySingleton.class) {
                if (obj == null) {
                    obj = new LazySingleton();
                }

            }
        }
        return obj;
    }
}

//Issue is when Multiple threads work parallel
//Issue : Synchronization decrease performance;