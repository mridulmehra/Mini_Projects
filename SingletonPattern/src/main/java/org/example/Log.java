package org.example;

public class Log {
    public static void main(String[] args) {
        Runnable task1 = () -> {
            Logger logger = Logger.getInstance();
            logger.log("running Thread 1");
        };

        Runnable task2 = () -> {
            Logger logger = Logger.getInstance();
            logger.log("running Thread 2");
        };

        new Thread(task1).start();
        new Thread(task2).start();
//
//        Logger log1 = Logger.getInstance();
//        Logger log2 = Logger.getInstance();
//
//        log1.log("Application started now");
//        log2.log("Application started again");
//
//        if (log1 == log2) {
//            System.out.println(" logger1 === logger 2");
//        } else {
//            System.out.println("logger1 != logger2");
//        }
    }
}
