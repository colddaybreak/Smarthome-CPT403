package smarthome.devices;

import smarthome.enums.DeviceType;
import smarthome.interfaces.Dimable;

public class SmartLight extends Device implements Dimable {
    private int brightness; // 0-100%

    public SmartLight(String deviceId, String name) {
        super(deviceId, name, DeviceType.LIGHT);
        this.brightness = 0;
    }

    @Override
    public void turnOn() {
        isOn = true;
        System.out.println("Light " + name + " turned ON");
    }

    @Override
    public void turnOff() {
        isOn = false;
        brightness = 0;
        System.out.println("Light " + name + " turned OFF");
    }

    @Override
    public void setLevel(int level) {
        if (level < 0) level = 0;
        if (level > 100) level = 100;
        this.brightness = level;
        System.out.println("Light " + name + " brightness set to " + level + "%");
    }

    @Override
    public int getLevel() {
        return brightness;
    }

    @Override
    public String getStatus() {
        return String.format("Light: %s, Brightness: %d%%, On: %s, Online: %s",
                name, brightness, isOn, isOnline);
    }

    public int getBrightness() {
        return brightness;
    }
}