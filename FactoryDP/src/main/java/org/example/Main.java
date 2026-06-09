package org.example;

class Main{
    public static void main(String[] args) {
        MotorVehicleFactory factory = new CarFactory();
        MotorVehicle car = factory.create();
    }
}
