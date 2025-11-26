package smarthome.hub;

import smarthome.commands.Command;
import smarthome.devices.Device;

import java.util.ArrayList;
import java.util.List;

public class DeviceGroup {
    private String groupId;
    private String groupName;
    private List<Device> devices;

    public DeviceGroup(String groupId, String groupName) {
        this.groupId = groupId;
        this.groupName = groupName;
        this.devices = new ArrayList<>();
    }

    public void addDevice(Device device) {
        if (!devices.contains(device)) {
            devices.add(device);
            System.out.println("Device " + device.getName() + " added to group " + groupName);
        }
    }

    public void removeDevice(Device device) {
        devices.remove(device);
        System.out.println("Device " + device.getName() + " removed from group " + groupName);
    }

    public void executeCommand(Command command) {
        for (Device device : devices) {
            command.execute(device);
        }
    }

    // Getters
    public String getGroupId() { return groupId; }
    public String getGroupName() { return groupName; }
    public List<Device> getDevices() { return new ArrayList<>(devices); }

    @Override
    public String toString() {
        return String.format("DeviceGroup{id='%s', name='%s', deviceCount=%d}",
                groupId, groupName, devices.size());
    }
}