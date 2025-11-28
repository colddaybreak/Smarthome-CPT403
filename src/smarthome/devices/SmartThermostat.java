package smarthome.devices;

import smarthome.enums.DeviceType;
import smarthome.interfaces.TemperatureControllable;

public class SmartThermostat extends Device implements TemperatureControllable {
    private double targetTemperature;
    private double currentTemperature;

    public SmartThermostat(String deviceId, String name) {
        super(deviceId, name, DeviceType.THERMOSTAT);
        this.targetTemperature = 21.0; // Default temperature
        this.currentTemperature = 20.0;
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("Thermostat " + name + " turned ON");
    }

    @Override
    public void turnOff() {
        isOn = false;
        System.out.println("Thermostat " + name + " turned OFF");
    }

    @Override
    public void setTemperature(double temp) {
        this.targetTemperature = temp;
        System.out.println("Thermostat " + name + " set to " + temp + "°C");
    }

    @Override
    public double getTemperature() {
        return targetTemperature;
    }

    @Override
    public String getStatus() {
        return String.format("Thermostat: %s, Target: %.1f°C, Current: %.1f°C, On: %s, Online: %s",
                name, targetTemperature, currentTemperature, isOn ,isOnline);
    }

    public double getCurrentTemperature() {
        return currentTemperature;
    }

    public void setCurrentTemperature(double currentTemperature) {
        this.currentTemperature = currentTemperature;
    }
}