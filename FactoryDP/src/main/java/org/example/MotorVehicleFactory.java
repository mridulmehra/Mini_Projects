package org.example;

public abstract class MotorVehicleFactory {
    protected abstract MotorVehicle createMotorVehicle();
    public MotorVehicle create(){
        MotorVehicle vehicle = createMotorVehicle();
        vehicle.start();
        return vehicle;
    }
}
