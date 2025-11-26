package smarthome.commands;

import smarthome.devices.Device;
import smarthome.devices.SmartThermostat;
import smarthome.interfaces.TemperatureControllable;

public class SetTemperatureCommand implements Command {
    private double temperature;
    private double previousTemperature;

    public SetTemperatureCommand(double temperature) {
        this.temperature = temperature;
    }

    @Override
    public void execute(Device device) {
        if (device instanceof TemperatureControllable) {
            SmartThermostat thermostat = (SmartThermostat) device;
            previousTemperature = thermostat.getTemperature();
            thermostat.setTemperature(temperature);
        }
    }

    @Override
    public void undo() {
        System.out.println("Undo temperature setting");
    }
}