package smarthome.commands;

import smarthome.devices.Device;

public class TurnOnCommand implements Command {
    @Override
    public void execute(Device device) {
        device.turnOn();
    }

    @Override
    public void undo() {
        // Implementation would store previous state
        System.out.println("Undo turn on command");
    }
}