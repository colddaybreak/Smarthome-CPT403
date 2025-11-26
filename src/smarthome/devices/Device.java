package smarthome.devices;

import smarthome.enums.DeviceType;
import smarthome.interfaces.Controllable;

public abstract class Device implements Controllable {
    protected String deviceId;
    protected String name;
    protected DeviceType type;
    protected boolean isOnline;
    protected boolean isOn;

    public Device(String deviceId, String name, DeviceType type) {
        this.deviceId = deviceId;
        this.name = name;
        this.type = type;
        this.isOnline = true;
        this.isOn = false;
    }

    // Getters and setters
    public String getDeviceId() { return deviceId; }
    public String getName() { return name; }
    public DeviceType getType() { return type; }
    public boolean isOnline() { return isOnline; }
    public void setOnline(boolean online) { isOnline = online; }

    @Override
    public boolean isOn() { return isOn; }

    public abstract String getStatus();

    @Override
    public String toString() {
        return String.format("Device{id='%s', name='%s', type=%s, online=%s, on=%s}",
                deviceId, name, type, isOnline, isOn);
    }
}