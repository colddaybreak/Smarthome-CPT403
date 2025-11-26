package smarthome.devices;

import smarthome.enums.DeviceType;

public class SmartLock extends Device {
    private boolean isLocked;

    public SmartLock(String deviceId, String name) {
        super(deviceId, name, DeviceType.LOCK);
        this.isLocked = true; // Default to locked for security
    }

    @Override
    public void turnOn() {
        // For locks, turnOn means unlock
        unlock();
    }

    @Override
    public void turnOff() {
        // For locks, turnOff means lock
        lock();
    }

    public void lock() {
        isLocked = true;
        isOn = false;
        System.out.println("Lock " + name + " LOCKED");
    }

    public void unlock() {
        isLocked = false;
        isOn = true;
        System.out.println("Lock " + name + " UNLOCKED");
    }

    public boolean isLocked() {
        return isLocked;
    }

    @Override
    public String getStatus() {
        return String.format("Lock: %s, Locked: %s, Online: %s", name, isLocked, isOnline);
    }
}