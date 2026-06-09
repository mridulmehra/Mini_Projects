package org.example;

public class Car extends Vehicle{

    @Override
    void startEngine() {
        System.out.println("Car Engine Started");
    }

    @Override
    void stopEngine() {
        System.out.println("Car Engine Stopped");
    }

    void fuck(){
        System.out.println("Fuckkk");
    }
}
