package org.example;

public class BikeFactory extends MotorVehicleFactory {
    @Override
    protected MotorVehicle createMotorVehicle() {
        return new Bike();
    }
}
