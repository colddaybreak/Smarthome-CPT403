package smarthome.commands;

import smarthome.devices.Device;

public interface Command {
    void execute(Device device);
    void undo();
}