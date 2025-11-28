package smarthome.devices;

import smarthome.enums.DeviceType;
import smarthome.interfaces.Controllable;

public class SmartMassageChair extends Device implements Controllable {
    private int massageIntensity; // 1-10
    private int backrestAngle; // 70-180 degrees
    private boolean isOn;
    private boolean isMassaging;

    public SmartMassageChair(String deviceId, String name) {
        super(deviceId, name, DeviceType.MASSAGE_CHAIR);
        this.massageIntensity = 5;
        this.backrestAngle = 90;
        this.isOn = false;
        this.isMassaging = false;
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println("Massage Chair " + name + " turned ON");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        this.isMassaging = false;
        System.out.println("Massage Chair " + name + " turned OFF");
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    public void setMassageIntensity(int intensity) {
        if (intensity >= 1 && intensity <= 10) {
            this.massageIntensity = intensity;
            System.out.println("Massage Chair " + name + " intensity set to " + intensity);
        }
    }

    public int getMassageIntensity() {
        return massageIntensity;
    }

    public void setBackrestAngle(int angle) {
        if (angle >= 70 && angle <= 180) {
            this.backrestAngle = angle;
            System.out.println("Massage Chair " + name + " backrest angle set to " + angle + " degrees");
        }
    }

    public int getBackrestAngle() {
        return backrestAngle;
    }

    public void startMassage() {
        if (isOn) {
            this.isMassaging = true;
            System.out.println("Massage Chair " + name + " started massaging at intensity " + massageIntensity);
        }
    }

    public void stopMassage() {
        this.isMassaging = false;
        System.out.println("Massage Chair " + name + " stopped massaging");
    }

    public boolean isMassaging() {
        return isMassaging;
    }

    @Override
    public String getStatus() {
        return String.format("Massage Chair: %s, Intensity: %d, Angle: %d°, Massaging: %s, On: %s, Online: %s",
                name, massageIntensity, backrestAngle, isMassaging, isOn ,isOnline);
    }
}