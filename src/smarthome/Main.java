package smarthome;

import smarthome.commands.*;
import smarthome.devices.*;
import smarthome.hub.DeviceGroup;
import smarthome.hub.SmartHomeHub;
import smarthome.scenes.SceneConfig;
import smarthome.users.User;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Initialize the smart home hub
        SmartHomeHub hub = new SmartHomeHub();

        // Create devices
        SmartLight livingRoomLight = new SmartLight("light1", "Living Room Light");
        SmartLight kitchenLight = new SmartLight("light2", "Kitchen Light");
        SmartThermostat livingRoomThermo = new SmartThermostat("thermo1", "Living Room Thermostat");
        SmartLock frontDoorLock = new SmartLock("lock1", "Front Door Lock");

        // Add devices to hub
        hub.addDevice(livingRoomLight);
        hub.addDevice(kitchenLight);
        hub.addDevice(livingRoomThermo);
        hub.addDevice(frontDoorLock);

        // Create a user
        User user = new User("user1", "John Doe", hub);

        // Test individual device control
        System.out.println("=== Testing Individual Device Control ===");
        user.controlDevice("light1", new TurnOnCommand());
        user.controlDevice("light1", new SetBrightnessCommand(75));
        user.controlDevice("thermo1", new SetTemperatureCommand(22.5));
        user.controlDevice("lock1", new TurnOffCommand()); // Lock the door

        // Create device groups
        System.out.println("\n=== Creating Device Groups ===");
        hub.createGroup("group1", "All Lights", Arrays.asList("light1", "light2"));
        hub.createGroup("group2", "Living Room Devices", Arrays.asList("light1", "thermo1"));

        // Test group commands
        System.out.println("\n=== Testing Group Commands ===");
        hub.executeGroupCommand("group1", new TurnOnCommand());
        hub.executeGroupCommand("group1", new SetBrightnessCommand(50));

        // Create scenes
        System.out.println("\n=== Creating Scenes ===");

        // Movie Night Scene
        SceneConfig movieNightConfig = new SceneConfig();
        Map<String, Object> lightConfig = new HashMap<>();
        lightConfig.put("power", true);
        lightConfig.put("brightness", 20);
        movieNightConfig.addDeviceConfig("light1", lightConfig);

        Map<String, Object> thermoConfig = new HashMap<>();
        thermoConfig.put("power", true);
        thermoConfig.put("temperature", 20.0);
        movieNightConfig.addDeviceConfig("thermo1", thermoConfig);

        Map<String, Object> lockConfig = new HashMap<>();
        lockConfig.put("power", false); // Lock the door
        lockConfig.put("locked", true);
        movieNightConfig.addDeviceConfig("lock1", lockConfig);

        hub.createScene("scene1", "Movie Night", movieNightConfig.getDeviceConfigs());

        // Good Morning Scene
        SceneConfig morningConfig = new SceneConfig();
        Map<String, Object> kitchenLightConfig = new HashMap<>();
        kitchenLightConfig.put("power", true);
        kitchenLightConfig.put("brightness", 100);
        morningConfig.addDeviceConfig("light2", kitchenLightConfig);

        Map<String, Object> morningThermoConfig = new HashMap<>();
        morningThermoConfig.put("power", true);
        morningThermoConfig.put("temperature", 21.0);
        morningConfig.addDeviceConfig("thermo1", morningThermoConfig);

        hub.createScene("scene2", "Good Morning", morningConfig.getDeviceConfigs());

        // Test scenes
        System.out.println("\n=== Testing Scenes ===");
        hub.activateScene("scene1"); // Activate Movie Night
        System.out.println("---");
        hub.activateScene("scene2"); // Activate Good Morning

        // Display final status
        hub.displayStatus();
    }
}