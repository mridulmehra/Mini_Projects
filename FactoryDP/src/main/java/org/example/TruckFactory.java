package org.example;

public class TruckFactory extends MotorVehicleFactory{
    @Override
    protected MotorVehicle createMotorVehicle() {
        return new Truck();
    }
}
