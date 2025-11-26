package smarthome.hub;

import smarthome.commands.Command;
import smarthome.devices.Device;
import smarthome.scenes.DeviceState;
import smarthome.scenes.Scene;

import java.util.*;

public class SmartHomeHub {
    private Map<String, Device> devices;
    private Map<String, DeviceGroup> groups;
    private Map<String, Scene> scenes;

    public SmartHomeHub() {
        this.devices = new HashMap<>();
        this.groups = new HashMap<>();
        this.scenes = new HashMap<>();
    }

    // Device management
    public void addDevice(Device device) {
        devices.put(device.getDeviceId(), device);
        System.out.println("Device added: " + device.getName());
    }

    public void removeDevice(String deviceId) {
        Device device = devices.remove(deviceId);
        if (device != null) {
            // Remove from all groups
            for (DeviceGroup group : groups.values()) {
                group.removeDevice(device);
            }
            System.out.println("Device removed: " + device.getName());
        }
    }

    public Device getDevice(String deviceId) {
        return devices.get(deviceId);
    }

    public List<Device> getAllDevices() {
        return new ArrayList<>(devices.values());
    }

    // Group management
    public void createGroup(String groupId, String groupName, List<String> deviceIds) {
        DeviceGroup group = new DeviceGroup(groupId, groupName);
        for (String deviceId : deviceIds) {
            Device device = devices.get(deviceId);
            if (device != null) {
                group.addDevice(device);
            }
        }
        groups.put(groupId, group);
        System.out.println("Group created: " + groupName);
    }

    public void executeGroupCommand(String groupId, Command command) {
        DeviceGroup group = groups.get(groupId);
        if (group != null) {
            group.executeCommand(command);
        }
    }

    // Scene management
    public void createScene(String sceneId, String sceneName, Map<String, Map<String, Object>> deviceConfigs) {
        Scene scene = new Scene(sceneId, sceneName);

        for (Map.Entry<String, Map<String, Object>> entry : deviceConfigs.entrySet()) {
            String deviceId = entry.getKey();
            Map<String, Object> config = entry.getValue();

            Device device = devices.get(deviceId);
            if (device != null) {
                DeviceState state = new DeviceState(deviceId);
                for (Map.Entry<String, Object> configEntry : config.entrySet()) {
                    state.setProperty(configEntry.getKey(), configEntry.getValue());
                }
                scene.addDeviceState(device, state);
            }
        }

        scenes.put(sceneId, scene);
        System.out.println("Scene created: " + sceneName);
    }

    public void activateScene(String sceneId) {
        Scene scene = scenes.get(sceneId);
        if (scene != null) {
            scene.activate();
        }
    }

    // Getters
    public Map<String, DeviceGroup> getGroups() { return new HashMap<>(groups); }
    public Map<String, Scene> getScenes() { return new HashMap<>(scenes); }

    public void displayStatus() {
        System.out.println("\n=== Smart Home Status ===");
        System.out.println("Devices: " + devices.size());
        System.out.println("Groups: " + groups.size());
        System.out.println("Scenes: " + scenes.size());

        System.out.println("\nDevice Details:");
        for (Device device : devices.values()) {
            System.out.println("  - " + device.getStatus());
        }
    }
}