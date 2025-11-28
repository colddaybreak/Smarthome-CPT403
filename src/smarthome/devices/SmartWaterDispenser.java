package smarthome.devices;

import smarthome.enums.DeviceType;
import smarthome.interfaces.Controllable;

public class SmartWaterDispenser extends Device implements Controllable {
    private int temperature; // in Celsius
    private String mode; // "boil", "tea", "coffee"
    private boolean isOn;

    public SmartWaterDispenser(String deviceId, String name) {
        super(deviceId, name, DeviceType.WATER_DISPENSER);
        this.temperature = 25;
        this.mode = "boil";
        this.isOn = false;
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println("Water Dispenser " + name + " turned ON");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        System.out.println("Water Dispenser " + name + " turned OFF");
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    public void setTemperature(int temperature) {
        if (temperature >= 25 && temperature <= 100) {
            this.temperature = temperature;
            System.out.println("Water Dispenser " + name + " temperature set to " + temperature + "°C");
        }
    }

    public int getTemperature() {
        return temperature;
    }

    public void setMode(String mode) {
        if (mode.equals("boil") || mode.equals("tea") || mode.equals("coffee")) {
            this.mode = mode;
            System.out.println("Water Dispenser " + name + " mode set to " + mode);

            // Set appropriate temperature for each mode
            switch (mode) {
                case "boil":
                    setTemperature(100);
                    break;
                case "tea":
                    setTemperature(85);
                    break;
                case "coffee":
                    setTemperature(90);
                    break;
            }
        }
    }

    public String getMode() {
        return mode;
    }

    @Override
    public String getStatus() {
        return String.format("Water Dispenser: %s, Temperature: %d°C, Mode: %s, On: %s, Online: %s",
                name, temperature, mode, isOn, isOnline);
    }
}