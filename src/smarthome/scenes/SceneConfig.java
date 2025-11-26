// scenes/SceneConfig.java
package smarthome.scenes;

import java.util.HashMap;
import java.util.Map;

public class SceneConfig {
    private Map<String, Map<String, Object>> deviceConfigs;

    public SceneConfig() {
        this.deviceConfigs = new HashMap<>();
    }

    public void addDeviceConfig(String deviceId, Map<String, Object> config) {
        deviceConfigs.put(deviceId, new HashMap<>(config));
    }

    public Map<String, Map<String, Object>> getDeviceConfigs() {
        return new HashMap<>(deviceConfigs);
    }
}