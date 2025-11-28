package smarthome.devices;

import smarthome.enums.DeviceType;
import smarthome.interfaces.Controllable;

public class SmartTV extends Device implements Controllable {
    private int channel;
    private int volume;
    private boolean isMuted;
    private boolean isOn;

    public SmartTV(String deviceId, String name) {
        super(deviceId, name, DeviceType.TV);
        this.channel = 1;
        this.volume = 50;
        this.isMuted = false;
        this.isOn = false;
    }

    @Override
    public void turnOn() {
        this.isOn = true;
        System.out.println("TV " + name + " turned ON");
    }

    @Override
    public void turnOff() {
        this.isOn = false;
        System.out.println("TV " + name + " turned OFF");
    }

    @Override
    public boolean isOn() {
        return isOn;
    }

    public void setChannel(int channel) {
        if (channel > 0) {
            this.channel = channel;
            System.out.println("TV " + name + " switched to channel " + channel);
        }
    }

    public int getChannel() {
        return channel;
    }

    public void setVolume(int volume) {
        if (volume >= 0 && volume <= 100) {
            this.volume = volume;
            System.out.println("TV " + name + " volume set to " + volume);
        }
    }

    public int getVolume() {
        return volume;
    }

    public void mute() {
        this.isMuted = true;
        System.out.println("TV " + name + " muted");
    }

    public void unmute() {
        this.isMuted = false;
        System.out.println("TV " + name + " unmuted");
    }

    public boolean isMuted() {
        return isMuted;
    }

    @Override
    public String getStatus() {
        return String.format("TV: %s, Channel: %d, Volume: %d, Muted: %s, On: %s, Online: %s",
                name, channel, volume, isMuted, isOn, isOnline);
    }
}