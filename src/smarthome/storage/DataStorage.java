// storage/DataStorage.java
package smarthome.storage;

import smarthome.devices.Device;
import smarthome.hub.DeviceGroup;
import smarthome.scenes.Scene;

import java.util.HashMap;
import java.util.Map;

public class DataStorage {
    private static DataStorage instance;
    private Map<String, Device> devices;
    private Map<String, DeviceGroup> groups;
    private Map<String, Scene> scenes;

    private DataStorage() {
        this.devices = new HashMap<>();
        this.groups = new HashMap<>();
        this.scenes = new HashMap<>();
    }

    public static synchronized DataStorage getInstance() {
        if (instance == null) {
            instance = new DataStorage();
        }
        return instance;
    }

    // Device storage methods
    public void saveDevice(Device device) {
        devices.put(device.getDeviceId(), device);
    }

    public Device loadDevice(String deviceId) {
        return devices.get(deviceId);
    }

    public Map<String, Device> getAllDevices() {
        return new HashMap<>(devices);
    }

    // Group storage methods
    public void saveGroup(DeviceGroup group) {
        groups.put(group.getGroupId(), group);
    }

    public DeviceGroup loadGroup(String groupId) {
        return groups.get(groupId);
    }

    // Scene storage methods
    public void saveScene(Scene scene) {
        scenes.put(scene.getSceneId(), scene);
    }

    public Scene loadScene(String sceneId) {
        return scenes.get(sceneId);
    }
}