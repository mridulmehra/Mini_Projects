package org.example;

public class Logger {
    private static volatile Logger instance;

    private Logger() {

    }

    // DoubleChecked used
    public static Logger getInstance() {
        if (instance == null) {
            synchronized (Logger.class) {
                if (instance == null) {
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    public void log(String message) {
        System.out.println(message + " with hashCode: " + this.hashCode());
    }
}
