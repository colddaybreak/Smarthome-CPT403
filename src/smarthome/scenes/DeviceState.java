package smarthome.scenes;

import java.util.HashMap;
import java.util.Map;

public class DeviceState {
    private String deviceId;
    private Map<String, Object> stateProperties;

    public DeviceState(String deviceId) {
        this.deviceId = deviceId;
        this.stateProperties = new HashMap<>();
    }

    public String getDeviceId() {
        return deviceId;
    }

    public Object getProperty(String key) {
        return stateProperties.get(key);
    }

    public void setProperty(String key, Object value) {
        stateProperties.put(key, value);
    }

    public Map<String, Object> getStateProperties() {
        return new HashMap<>(stateProperties);
    }

    @Override
    public String toString() {
        return "DeviceState{deviceId='" + deviceId + "', properties=" + stateProperties + "}";
    }
}