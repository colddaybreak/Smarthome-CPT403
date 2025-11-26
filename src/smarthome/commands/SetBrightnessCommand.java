package smarthome.commands;

import smarthome.devices.Device;
import smarthome.devices.SmartLight;
import smarthome.interfaces.Dimable;

public class SetBrightnessCommand implements Command {
    private int brightness;
    private int previousBrightness;

    public SetBrightnessCommand(int brightness) {
        this.brightness = brightness;
    }

    @Override
    public void execute(Device device) {
        if (device instanceof Dimable) {
            SmartLight light = (SmartLight) device;
            previousBrightness = light.getBrightness();
            light.setLevel(brightness);
        }
    }

    @Override
    public void undo() {
        System.out.println("Undo brightness setting");
    }
}