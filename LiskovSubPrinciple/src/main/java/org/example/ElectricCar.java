package org.example;

public class ElectricCar extends Vehicle{

    @Override
    void startEngine() {
        System.out.println("ElectricCar Engine Started");
    }

    @Override
    void stopEngine() {
        System.out.println("ElectricCar Engine Stopped");
    }
}
