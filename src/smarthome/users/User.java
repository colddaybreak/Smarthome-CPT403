package smarthome.users;

import smarthome.commands.Command;
import smarthome.hub.SmartHomeHub;
import smarthome.scenes.SceneConfig;

import java.util.Map;

public class User {
    private String userId;
    private String username;
    private SmartHomeHub hub;

    public User(String userId, String username, SmartHomeHub hub) {
        this.userId = userId;
        this.username = username;
        this.hub = hub;
    }

    public void controlDevice(String deviceId, Command command) {
        var device = hub.getDevice(deviceId);
        if (device != null) {
            command.execute(device);
        }
    }

    public String viewDeviceStatus(String deviceId) {
        var device = hub.getDevice(deviceId);
        return device != null ? device.getStatus() : "Device not found";
    }

    public void createScene(String sceneId, String sceneName, SceneConfig config) {
        hub.createScene(sceneId, sceneName, config.getDeviceConfigs());
    }

    public void executeScene(String sceneName) {
        hub.activateScene(sceneName);
    }

    // Getters
    public String getUserId() { return userId; }
    public String getUsername() { return username; }

    @Override
    public String toString() {
        return String.format("User{id='%s', name='%s'}", userId, username);
    }
}