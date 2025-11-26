package smarthome.commands;

import smarthome.devices.Device;

public class TurnOffCommand implements Command {
    @Override
    public void execute(Device device) {
        device.turnOff();
    }

    @Override
    public void undo() {
        System.out.println("Undo turn off command");
    }
}