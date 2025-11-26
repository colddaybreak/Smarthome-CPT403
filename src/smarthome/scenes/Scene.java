package smarthome.scenes;

import smarthome.devices.Device;
import smarthome.hub.SmartHomeHub;

import java.util.HashMap;
import java.util.Map;

public class Scene {
    private String sceneId;
    private String sceneName;
    private Map<Device, DeviceState> deviceStates;

    public Scene(String sceneId, String sceneName) {
        this.sceneId = sceneId;
        this.sceneName = sceneName;
        this.deviceStates = new HashMap<>();
    }

    public void activate() {
        System.out.println("Activating scene: " + sceneName);
        for (Map.Entry<Device, DeviceState> entry : deviceStates.entrySet()) {
            applyStateToDevice(entry.getKey(), entry.getValue());
        }
    }

    private void applyStateToDevice(Device device, DeviceState state) {
        Map<String, Object> properties = state.getStateProperties();

        for (Map.Entry<String, Object> prop : properties.entrySet()) {
            String key = prop.getKey();
            Object value = prop.getValue();

            switch (key) {
                case "power":
                    if (value instanceof Boolean) {
                        if ((Boolean) value) device.turnOn();
                        else device.turnOff();
                    }
                    break;
                case "brightness":
                    if (device instanceof smarthome.interfaces.Dimable && value instanceof Integer) {
                        ((smarthome.interfaces.Dimable) device).setLevel((Integer) value);
                    }
                    break;
                case "temperature":
                    if (device instanceof smarthome.interfaces.TemperatureControllable && value instanceof Double) {
                        ((smarthome.interfaces.TemperatureControllable) device).setTemperature((Double) value);
                    }
                    break;
                case "locked":
                    if (device instanceof smarthome.devices.SmartLock && value instanceof Boolean) {
                        if ((Boolean) value) ((smarthome.devices.SmartLock) device).lock();
                        else ((smarthome.devices.SmartLock) device).unlock();
                    }
                    break;
                case "channel":
                    if (device instanceof smarthome.devices.SmartTV && value instanceof Integer) {
                        ((smarthome.devices.SmartTV) device).setChannel((Integer) value);
                    }
                    break;
                case "volume":
                    if (device instanceof smarthome.devices.SmartTV && value instanceof Integer) {
                        ((smarthome.devices.SmartTV) device).setVolume((Integer) value);
                    }
                    break;
                case "mode":
                    if (device instanceof smarthome.devices.SmartWaterDispenser && value instanceof String) {
                        ((smarthome.devices.SmartWaterDispenser) device).setMode((String) value);
                    }
                    break;
                case "massageIntensity":
                    if (device instanceof smarthome.devices.SmartMassageChair && value instanceof Integer) {
                        ((smarthome.devices.SmartMassageChair) device).setMassageIntensity((Integer) value);
                    }
                    break;
                case "backrestAngle":
                    if (device instanceof smarthome.devices.SmartMassageChair && value instanceof Integer) {
                        ((smarthome.devices.SmartMassageChair) device).setBackrestAngle((Integer) value);
                    }
                    break;
                case "massaging":
                    if (device instanceof smarthome.devices.SmartMassageChair && value instanceof Boolean) {
                        if ((Boolean) value) ((smarthome.devices.SmartMassageChair) device).startMassage();
                        else ((smarthome.devices.SmartMassageChair) device).stopMassage();
                    }
                    break;
            }
        }
    }

    public void addDeviceState(Device device, DeviceState state) {
        deviceStates.put(device, state);
    }

    // Getters
    public String getSceneId() { return sceneId; }
    public String getSceneName() { return sceneName; }
    public Map<Device, DeviceState> getDeviceStates() { return new HashMap<>(deviceStates); }

    @Override
    public String toString() {
        return String.format("Scene{id='%s', name='%s', deviceCount=%d}",
                sceneId, sceneName, deviceStates.size());
    }
}