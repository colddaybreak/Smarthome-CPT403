// SmartHomeApp.java
package smarthome;

import smarthome.commands.*;
import smarthome.devices.*;
import smarthome.hub.SmartHomeHub;
import smarthome.users.User;

import java.util.*;

public class SmartHomeApp {
    private SmartHomeHub hub;
    private User currentUser;
    private Scanner scanner;
    private boolean isRunning;

    public SmartHomeApp() {
        this.hub = new SmartHomeHub();
        this.scanner = new Scanner(System.in);
        this.isRunning = true;
        initializeSampleData();
    }

    private void initializeSampleData() {
        // Create sample devices
        SmartLight livingRoomLight = new SmartLight("light1", "Living Room Light");
        SmartLight kitchenLight = new SmartLight("light2", "Kitchen Light");
        SmartLight bedroomLight = new SmartLight("light3", "Bedroom Light");
        SmartThermostat livingRoomThermo = new SmartThermostat("thermo1", "Living Room Thermostat");
        SmartThermostat bedroomThermo = new SmartThermostat("thermo2", "Bedroom Thermostat");
        SmartLock frontDoorLock = new SmartLock("lock1", "Front Door Lock");
        SmartLock backDoorLock = new SmartLock("lock2", "Back Door Lock");
        SmartTV livingRoomTV = new SmartTV("tv1", "Living Room TV");
        SmartWaterDispenser kitchenDispenser = new SmartWaterDispenser("dispenser1", "Kitchen Water Dispenser");
        SmartMassageChair livingRoomChair = new SmartMassageChair("chair1", "Living Room Massage Chair");

        // Add devices to hub
        hub.addDevice(livingRoomLight);
        hub.addDevice(kitchenLight);
        hub.addDevice(bedroomLight);
        hub.addDevice(livingRoomThermo);
        hub.addDevice(bedroomThermo);
        hub.addDevice(frontDoorLock);
        hub.addDevice(backDoorLock);
        hub.addDevice(livingRoomTV);
        hub.addDevice(kitchenDispenser);
        hub.addDevice(livingRoomChair);

        // Create sample user
        currentUser = new User("user1", "SmartHome User", hub);

        // Create sample groups
        hub.createGroup("group1", "All Lights", Arrays.asList("light1", "light2", "light3"));
        hub.createGroup("group2", "Living Room", Arrays.asList("light1", "thermo1", "tv1", "chair1"));
        hub.createGroup("group3", "Bedroom", Arrays.asList("light3", "thermo2"));
        hub.createGroup("group4", "Doors", Arrays.asList("lock1", "lock2"));
        hub.createGroup("group5", "Entertainment", Arrays.asList("tv1", "chair1"));
        hub.createGroup("group6", "Kitchen", Arrays.asList("light2", "dispenser1"));

        // Create sample scenes
        createSampleScenes();

        System.out.println("✅ Sample data initialized successfully!");
    }

    private void createSampleScenes() {
        // Movie Night Scene
        Map<String, Map<String, Object>> movieNightConfig = new HashMap<>();

        Map<String, Object> livingRoomLightConfig = new HashMap<>();
        livingRoomLightConfig.put("power", true);
        livingRoomLightConfig.put("brightness", 20);
        movieNightConfig.put("light1", livingRoomLightConfig);

        Map<String, Object> kitchenLightConfig = new HashMap<>();
        kitchenLightConfig.put("power", false);
        movieNightConfig.put("light2", kitchenLightConfig);

        Map<String, Object> thermoConfig = new HashMap<>();
        thermoConfig.put("power", true);
        thermoConfig.put("temperature", 20.0);
        movieNightConfig.put("thermo1", thermoConfig);

        Map<String, Object> lockConfig = new HashMap<>();
        lockConfig.put("power", false);
        lockConfig.put("locked", true);
        movieNightConfig.put("lock1", lockConfig);

        Map<String, Object> tvConfig = new HashMap<>();
        tvConfig.put("power", true);
        tvConfig.put("channel", 6);
        tvConfig.put("volume", 60);
        movieNightConfig.put("tv1", tvConfig);

        hub.createScene("scene1", "Movie Night", movieNightConfig);

        // Good Morning Scene
        Map<String, Map<String, Object>> morningConfig = new HashMap<>();

        Map<String, Object> bedroomLightConfig = new HashMap<>();
        bedroomLightConfig.put("power", true);
        bedroomLightConfig.put("brightness", 80);
        morningConfig.put("light3", bedroomLightConfig);

        Map<String, Object> morningThermoConfig = new HashMap<>();
        morningThermoConfig.put("power", true);
        morningThermoConfig.put("temperature", 21.0);
        morningConfig.put("thermo2", morningThermoConfig);

        Map<String, Object> doorConfig = new HashMap<>();
        doorConfig.put("power", true);
        doorConfig.put("locked", false);
        morningConfig.put("lock2", doorConfig);

        hub.createScene("scene2", "Good Morning", morningConfig);

        // Away Mode Scene
        Map<String, Map<String, Object>> awayConfig = new HashMap<>();

        Map<String, Object> allLightsOff = new HashMap<>();
        allLightsOff.put("power", false);
        awayConfig.put("light1", allLightsOff);
        awayConfig.put("light2", allLightsOff);
        awayConfig.put("light3", allLightsOff);

        Map<String, Object> thermoAway = new HashMap<>();
        thermoAway.put("power", true);
        thermoAway.put("temperature", 18.0);
        awayConfig.put("thermo1", thermoAway);
        awayConfig.put("thermo2", thermoAway);

        Map<String, Object> locksAway = new HashMap<>();
        locksAway.put("power", false);
        locksAway.put("locked", true);
        awayConfig.put("lock1", locksAway);
        awayConfig.put("lock2", locksAway);

        hub.createScene("scene3", "Away Mode", awayConfig);

        //TeaTime Scene
        Map<String, Map<String, Object>> teaTimeConfig = new HashMap<>();

        Map<String, Object> tvTeaConfig = new HashMap<>();
        tvTeaConfig.put("power", true);
        tvTeaConfig.put("channel", 3);
        tvTeaConfig.put("volume", 40);
        teaTimeConfig.put("tv1", tvTeaConfig);

        Map<String, Object> waterDispenserConfig = new HashMap<>();
        waterDispenserConfig.put("power", true);
        waterDispenserConfig.put("mode", "tea");
        waterDispenserConfig.put("temperature", 85);
        teaTimeConfig.put("dispenser1", waterDispenserConfig);

        Map<String, Object> chairConfig = new HashMap<>();
        chairConfig.put("power", true);
        chairConfig.put("massageIntensity", 3);
        chairConfig.put("backrestAngle", 120);
        chairConfig.put("massaging", true);
        teaTimeConfig.put("chair1", chairConfig);

        Map<String, Object> lightConfig = new HashMap<>();
        lightConfig.put("power", true);
        lightConfig.put("brightness", 50);
        teaTimeConfig.put("light1", lightConfig);

        hub.createScene("scene4", "Tea Time", teaTimeConfig);
    }


    public void start() {
        System.out.println("=========================================");
        System.out.println("    🏠 SMART HOME MANAGEMENT SYSTEM     ");
        System.out.println("=========================================");
        System.out.println("Welcome to your Smart Home Hub!");

        while (isRunning) {
            displayMainMenu();
            int choice = getIntInput("Please enter your choice: ");
            handleMainMenuChoice(choice);
        }

        scanner.close();
        System.out.println("Thank you for using Smart Home System. Goodbye! 👋");
    }

    private void displayMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("1. 📋 View System Status");
        System.out.println("2. 💡 Device Management");
        System.out.println("3. 👥 Group Management");
        System.out.println("4. 🎭 Scene Management");
        System.out.println("5. ⚡ Quick Actions");
        System.out.println("6. ❌ Exit System");
        System.out.println("-------------------");
    }

    private void handleMainMenuChoice(int choice) {
        switch (choice) {
            case 1:
                viewSystemStatus();
                break;
            case 2:
                deviceManagement();
                break;
            case 3:
                groupManagement();
                break;
            case 4:
                sceneManagement();
                break;
            case 5:
                quickActions();
                break;
            case 6:
                isRunning = false;
                break;
            default:
                System.out.println("❌ Invalid choice. Please try again.");
        }
    }

    private void viewSystemStatus() {
        System.out.println("\n=== SYSTEM STATUS ===");
        hub.displayStatus();
        pressAnyKeyToContinue();
    }

    private void deviceManagement() {
        boolean inDeviceMenu = true;

        while (inDeviceMenu) {
            System.out.println("\n--- DEVICE MANAGEMENT ---");
            System.out.println("1. 📱 List All Devices");
            System.out.println("2. 🔧 Control Individual Device");
            System.out.println("3. ➕ Add New Device");
            System.out.println("4. 🗑️ Remove Device");
            System.out.println("5. ↩️ Back to Main Menu");

            int choice = getIntInput("Please enter your choice: ");

            switch (choice) {
                case 1:
                    listAllDevices();
                    break;
                case 2:
                    controlIndividualDevice();
                    break;
                case 3:
                    addNewDevice();
                    break;
                case 4:
                    removeDevice();
                    break;
                case 5:
                    inDeviceMenu = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }

    private void listAllDevices() {
        System.out.println("\n--- ALL DEVICES ---");
        List<Device> devices = hub.getAllDevices();

        if (devices.isEmpty()) {
            System.out.println("No devices found in the system.");
            return;
        }

        for (int i = 0; i < devices.size(); i++) {
            Device device = devices.get(i);
            String status = device.isOnline() ? "🟢 Online" : "🔴 Offline";
            String power = device.isOn() ? "🟡 ON" : "⚪ OFF";
            System.out.printf("%d. %s - %s | %s%n",
                    i + 1, device.getName(), status, power);
            System.out.println("   " + device.getStatus());
        }
    }

    private void controlIndividualDevice() {
        List<Device> devices = hub.getAllDevices();

        if (devices.isEmpty()) {
            System.out.println("❌ No devices available to control.");
            return;
        }

        System.out.println("\n--- CONTROL DEVICE ---");
        for (int i = 0; i < devices.size(); i++) {
            System.out.println((i + 1) + ". " + devices.get(i).getName());
        }

        int deviceIndex = getIntInput("Select device to control: ") - 1;

        if (deviceIndex < 0 || deviceIndex >= devices.size()) {
            System.out.println("❌ Invalid device selection.");
            return;
        }

        Device selectedDevice = devices.get(deviceIndex);
        controlDeviceMenu(selectedDevice);
    }

    private void controlDeviceMenu(Device device) {
        boolean inControlMenu = true;

        while (inControlMenu) {
            System.out.println("\n--- CONTROLLING: " + device.getName() + " ---");
            System.out.println("Current Status: " + device.getStatus());
            System.out.println("1. 🔘 Turn ON");
            System.out.println("2. 🔘 Turn OFF");

            // Device-specific controls
            if (device instanceof SmartLight) {
                System.out.println("3. 💡 Set Brightness");
            } else if (device instanceof SmartThermostat) {
                System.out.println("3. 🌡️ Set Temperature");
            } else if (device instanceof SmartLock) {
                System.out.println("3. 🔒 Lock");
                System.out.println("4. 🔓 Unlock");
            }
            else if (device instanceof SmartTV) {
                System.out.println("3. 📺 Set Channel");
                System.out.println("4. 🔊 Set Volume");
                System.out.println("5. 🔇 Mute");
                System.out.println("6. 🔊 Unmute");
            } else if (device instanceof SmartWaterDispenser) {
                System.out.println("3. 💧 Set Temperature");
                System.out.println("4. 🍵 Set Mode");
            } else if (device instanceof SmartMassageChair) {
                System.out.println("3. 💆 Set Massage Intensity");
                System.out.println("4. 🪑 Set Backrest Angle");
                System.out.println("5. ▶️ Start Massage");
                System.out.println("6. ⏹️ Stop Massage");
            }

            System.out.println("0. ↩️ Back to Device Menu");

            int choice = getIntInput("Please enter your choice: ");

            switch (choice) {
                case 1:
                    device.turnOn();
                    System.out.println("✅ Device turned ON");
                    break;
                case 2:
                    device.turnOff();
                    System.out.println("✅ Device turned OFF");
                    break;
                case 3:
                    handleDeviceSpecificControl1(device);
                    break;
                case 4:
                    handleDeviceSpecificControl2(device);
                    break;
                case 5:
                    handleDeviceSpecificControl3(device);
                    break;
                case 6:
                    handleDeviceSpecificControl4(device);
                    break;
                case 0:
                    inControlMenu = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }

    private void handleDeviceSpecificControl1(Device device) {
        if (device instanceof SmartLight) {
            int brightness = getIntInput("Enter brightness level (0-100): ");
            ((SmartLight) device).setLevel(brightness);
        } else if (device instanceof SmartThermostat) {
            double temp = getDoubleInput("Enter target temperature: ");
            ((SmartThermostat) device).setTemperature(temp);
        } else if (device instanceof SmartLock) {
            ((SmartLock) device).lock();
            System.out.println("✅ Door locked");
        } else if (device instanceof SmartTV) {
            int channel = getIntInput("Enter channel number: ");
            ((SmartTV) device).setChannel(channel);
        } else if (device instanceof SmartWaterDispenser) {
            int temp = getIntInput("Enter temperature (25-100): ");
            ((SmartWaterDispenser) device).setTemperature(temp);
        } else if (device instanceof SmartMassageChair) {
            int intensity = getIntInput("Enter massage intensity (1-10): ");
            ((SmartMassageChair) device).setMassageIntensity(intensity);
        }
    }

    private void handleDeviceSpecificControl2(Device device) {
        if (device instanceof SmartTV) {
            int volume = getIntInput("Enter volume level (0-100): ");
            ((SmartTV) device).setVolume(volume);
        } else if (device instanceof SmartWaterDispenser) {
            System.out.println("Select mode:");
            System.out.println("1. Boil");
            System.out.println("2. Tea");
            System.out.println("3. Coffee");
            int modeChoice = getIntInput("Enter mode choice: ");
            switch (modeChoice) {
                case 1: ((SmartWaterDispenser) device).setMode("boil"); break;
                case 2: ((SmartWaterDispenser) device).setMode("tea"); break;
                case 3: ((SmartWaterDispenser) device).setMode("coffee"); break;
                default: System.out.println("❌ Invalid mode choice.");
            }
        } else if (device instanceof SmartMassageChair) {
            int angle = getIntInput("Enter backrest angle (70-180): ");
            ((SmartMassageChair) device).setBackrestAngle(angle);
        }
    }

    private void handleDeviceSpecificControl3(Device device) {
        if (device instanceof SmartTV) {
            ((SmartTV) device).mute();
        } else if (device instanceof SmartMassageChair) {
            ((SmartMassageChair) device).startMassage();
        }
    }

    private void handleDeviceSpecificControl4(Device device) {
        if (device instanceof SmartTV) {
            ((SmartTV) device).unmute();
        } else if (device instanceof SmartMassageChair) {
            ((SmartMassageChair) device).stopMassage();
        }
    }

    private void addNewDevice() {
        System.out.println("\n--- ADD NEW DEVICE ---");
        System.out.println("Select device type:");
        System.out.println("1. 💡 Smart Light");
        System.out.println("2. 🌡️ Smart Thermostat");
        System.out.println("3. 🔒 Smart Lock");

        int typeChoice = getIntInput("Enter device type: ");

        String deviceId = getStringInput("Enter device ID: ");
        String deviceName = getStringInput("Enter device name: ");

        Device newDevice = null;

        switch (typeChoice) {
            case 1:
                newDevice = new SmartLight(deviceId, deviceName);
                break;
            case 2:
                newDevice = new SmartThermostat(deviceId, deviceName);
                break;
            case 3:
                newDevice = new SmartLock(deviceId, deviceName);
                break;
            default:
                System.out.println("❌ Invalid device type.");
                return;
        }

        hub.addDevice(newDevice);
        System.out.println("✅ Device added successfully: " + deviceName);
    }

    private void removeDevice() {
        List<Device> devices = hub.getAllDevices();

        if (devices.isEmpty()) {
            System.out.println("❌ No devices available to remove.");
            return;
        }

        System.out.println("\n--- REMOVE DEVICE ---");
        for (int i = 0; i < devices.size(); i++) {
            System.out.println((i + 1) + ". " + devices.get(i).getName());
        }

        int deviceIndex = getIntInput("Select device to remove: ") - 1;

        if (deviceIndex < 0 || deviceIndex >= devices.size()) {
            System.out.println("❌ Invalid device selection.");
            return;
        }

        Device deviceToRemove = devices.get(deviceIndex);
        hub.removeDevice(deviceToRemove.getDeviceId());
        System.out.println("✅ Device removed successfully: " + deviceToRemove.getName());
    }

    private void groupManagement() {
        boolean inGroupMenu = true;

        while (inGroupMenu) {
            System.out.println("\n--- GROUP MANAGEMENT ---");
            System.out.println("1. 👥 List All Groups");
            System.out.println("2. 🎯 Control Device Group");
            System.out.println("3. ➕ Create New Group");
            System.out.println("4. ↩️ Back to Main Menu");

            int choice = getIntInput("Please enter your choice: ");

            switch (choice) {
                case 1:
                    listAllGroups();
                    break;
                case 2:
                    controlDeviceGroup();
                    break;
                case 3:
                    createNewGroup();
                    break;
                case 4:
                    inGroupMenu = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }

    private void listAllGroups() {
        System.out.println("\n--- ALL GROUPS ---");
        var groups = hub.getGroups();

        if (groups.isEmpty()) {
            System.out.println("No groups found in the system.");
            return;
        }

        for (var entry : groups.entrySet()) {
            var group = entry.getValue();
            System.out.println("• " + group.getGroupName() + " (" + group.getDevices().size() + " devices)");
            for (Device device : group.getDevices()) {
                System.out.println("  └─ " + device.getName());
            }
        }
    }

    private void controlDeviceGroup() {
        var groups = hub.getGroups();

        if (groups.isEmpty()) {
            System.out.println("❌ No groups available to control.");
            return;
        }

        System.out.println("\n--- CONTROL GROUP ---");
        List<String> groupIds = new ArrayList<>(groups.keySet());

        for (int i = 0; i < groupIds.size(); i++) {
            var group = groups.get(groupIds.get(i));
            System.out.println((i + 1) + ". " + group.getGroupName());
        }

        int groupIndex = getIntInput("Select group to control: ") - 1;

        if (groupIndex < 0 || groupIndex >= groupIds.size()) {
            System.out.println("❌ Invalid group selection.");
            return;
        }

        String selectedGroupId = groupIds.get(groupIndex);
        controlGroupMenu(selectedGroupId);
    }

    private void controlGroupMenu(String groupId) {
        boolean inGroupControlMenu = true;
        var group = hub.getGroups().get(groupId);

        while (inGroupControlMenu) {
            System.out.println("\n--- CONTROLLING GROUP: " + group.getGroupName() + " ---");
            System.out.println("1. 🔘 Turn ALL ON");
            System.out.println("2. 🔘 Turn ALL OFF");
            System.out.println("3. 💡 Set Brightness (for lights)");
            System.out.println("4. 🌡️ Set Temperature (for thermostats)");
            System.out.println("0. ↩️ Back to Group Menu");

            int choice = getIntInput("Please enter your choice: ");

            switch (choice) {
                case 1:
                    hub.executeGroupCommand(groupId, new TurnOnCommand());
                    System.out.println("✅ All devices in group turned ON");
                    break;
                case 2:
                    hub.executeGroupCommand(groupId, new TurnOffCommand());
                    System.out.println("✅ All devices in group turned OFF");
                    break;
                case 3:
                    int brightness = getIntInput("Enter brightness level (0-100): ");
                    hub.executeGroupCommand(groupId, new SetBrightnessCommand(brightness));
                    break;
                case 4:
                    double temp = getDoubleInput("Enter target temperature: ");
                    hub.executeGroupCommand(groupId, new SetTemperatureCommand(temp));
                    break;
                case 0:
                    inGroupControlMenu = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }

    private void createNewGroup() {
        System.out.println("\n--- CREATE NEW GROUP ---");
        String groupId = getStringInput("Enter group ID: ");
        String groupName = getStringInput("Enter group name: ");

        List<Device> allDevices = hub.getAllDevices();
        List<String> selectedDeviceIds = new ArrayList<>();

        if (allDevices.isEmpty()) {
            System.out.println("❌ No devices available to add to group.");
            return;
        }

        System.out.println("Select devices to add to group (enter 0 when done):");
        for (int i = 0; i < allDevices.size(); i++) {
            System.out.println((i + 1) + ". " + allDevices.get(i).getName());
        }

        while (true) {
            int deviceChoice = getIntInput("Select device (0 to finish): ");
            if (deviceChoice == 0) break;
            if (deviceChoice > 0 && deviceChoice <= allDevices.size()) {
                selectedDeviceIds.add(allDevices.get(deviceChoice - 1).getDeviceId());
                System.out.println("✅ Device added to group selection");
            } else {
                System.out.println("❌ Invalid device selection.");
            }
        }

        if (selectedDeviceIds.isEmpty()) {
            System.out.println("❌ No devices selected. Group creation cancelled.");
            return;
        }

        hub.createGroup(groupId, groupName, selectedDeviceIds);
        System.out.println("✅ Group created successfully: " + groupName);
    }

    private void sceneManagement() {
        boolean inSceneMenu = true;

        while (inSceneMenu) {
            System.out.println("\n--- SCENE MANAGEMENT ---");
            System.out.println("1. 🎭 List All Scenes");
            System.out.println("2. ⚡ Activate Scene");
            System.out.println("3. ➕ Create New Scene");
            System.out.println("4. ↩️ Back to Main Menu");

            int choice = getIntInput("Please enter your choice: ");

            switch (choice) {
                case 1:
                    listAllScenes();
                    break;
                case 2:
                    activateScene();
                    break;
                case 3:
                    createNewScene();
                    break;
                case 4:
                    inSceneMenu = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }

    private void listAllScenes() {
        System.out.println("\n--- ALL SCENES ---");
        var scenes = hub.getScenes();

        if (scenes.isEmpty()) {
            System.out.println("No scenes found in the system.");
            return;
        }

        for (var entry : scenes.entrySet()) {
            var scene = entry.getValue();
            System.out.println("• " + scene.getSceneName());
            var deviceStates = scene.getDeviceStates();
            System.out.println("  Affects " + deviceStates.size() + " devices");
        }
    }

    private void activateScene() {
        var scenes = hub.getScenes();

        if (scenes.isEmpty()) {
            System.out.println("❌ No scenes available to activate.");
            return;
        }

        System.out.println("\n--- ACTIVATE SCENE ---");
        List<String> sceneIds = new ArrayList<>(scenes.keySet());

        for (int i = 0; i < sceneIds.size(); i++) {
            var scene = scenes.get(sceneIds.get(i));
            System.out.println((i + 1) + ". " + scene.getSceneName());
        }

        int sceneIndex = getIntInput("Select scene to activate: ") - 1;

        if (sceneIndex < 0 || sceneIndex >= sceneIds.size()) {
            System.out.println("❌ Invalid scene selection.");
            return;
        }

        String selectedSceneId = sceneIds.get(sceneIndex);
        var scene = scenes.get(selectedSceneId);

        System.out.println("🎬 Activating scene: " + scene.getSceneName());
        hub.activateScene(selectedSceneId);
        System.out.println("✅ Scene activated successfully!");
    }

    private void createNewScene() {
        System.out.println("\n--- CREATE NEW SCENE ---");
        String sceneId = getStringInput("Enter scene ID: ");
        String sceneName = getStringInput("Enter scene name: ");

        Map<String, Map<String, Object>> sceneConfig = new HashMap<>();
        List<Device> allDevices = hub.getAllDevices();

        if (allDevices.isEmpty()) {
            System.out.println("❌ No devices available to configure in scene.");
            return;
        }

        System.out.println("Configure devices for scene (enter 0 when done):");

        for (Device device : allDevices) {
            System.out.println("\nConfigure " + device.getName() + "?");
            System.out.println("1. Yes");
            System.out.println("2. No");

            int configureChoice = getIntInput("Your choice: ");

            if (configureChoice == 1) {
                Map<String, Object> deviceConfig = configureDeviceForScene(device);
                if (!deviceConfig.isEmpty()) {
                    sceneConfig.put(device.getDeviceId(), deviceConfig);
                    System.out.println("✅ Device configuration saved");
                }
            }
        }

        if (sceneConfig.isEmpty()) {
            System.out.println("❌ No devices configured. Scene creation cancelled.");
            return;
        }

        hub.createScene(sceneId, sceneName, sceneConfig);
        System.out.println("✅ Scene created successfully: " + sceneName);
    }

    private Map<String, Object> configureDeviceForScene(Device device) {
        Map<String, Object> config = new HashMap<>();

        System.out.println("Configuring " + device.getName() + ":");

        // Power state
        System.out.println("Should this device be ON or OFF in this scene?");
        System.out.println("1. ON");
        System.out.println("2. OFF");
        int powerChoice = getIntInput("Your choice: ");
        config.put("power", powerChoice == 1);

        // Device-specific configurations
        if (device instanceof SmartLight) {
            int brightness = getIntInput("Enter brightness level (0-100): ");
            config.put("brightness", brightness);
        } else if (device instanceof SmartThermostat) {
            double temperature = getDoubleInput("Enter target temperature: ");
            config.put("temperature", temperature);
        } else if (device instanceof SmartLock) {
            System.out.println("Should this lock be LOCKED or UNLOCKED?");
            System.out.println("1. LOCKED");
            System.out.println("2. UNLOCKED");
            int lockChoice = getIntInput("Your choice: ");
            config.put("locked", lockChoice == 1);
        }
        else if (device instanceof SmartTV) {
            int channel = getIntInput("Enter channel number: ");
            config.put("channel", channel);
            int volume = getIntInput("Enter volume level (0-100): ");
            config.put("volume", volume);
        } else if (device instanceof SmartWaterDispenser) {
            System.out.println("Select mode:");
            System.out.println("1. Boil");
            System.out.println("2. Tea");
            System.out.println("3. Coffee");
            int modeChoice = getIntInput("Your choice: ");
            switch (modeChoice) {
                case 1: config.put("mode", "boil"); break;
                case 2: config.put("mode", "tea"); break;
                case 3: config.put("mode", "coffee"); break;
            }
            int temp = getIntInput("Enter temperature (25-100): ");
            config.put("temperature", temp);
        } else if (device instanceof SmartMassageChair) {
            int intensity = getIntInput("Enter massage intensity (1-10): ");
            config.put("massageIntensity", intensity);
            int angle = getIntInput("Enter backrest angle (70-180): ");
            config.put("backrestAngle", angle);
            System.out.println("Should massage be active in this scene?");
            System.out.println("1. Yes");
            System.out.println("2. No");
            int massageChoice = getIntInput("Your choice: ");
            config.put("massaging", massageChoice == 1);
        }

        return config;
    }

    private void quickActions() {
        boolean inQuickActions = true;

        while (inQuickActions) {
            System.out.println("\n--- QUICK ACTIONS ---");
            System.out.println("1. 🏠 Turn ON All Lights");
            System.out.println("2. 🚫 Turn OFF All Lights");
            System.out.println("3. 🔒 Lock All Doors");
            System.out.println("4. 🔓 Unlock All Doors");
            System.out.println("5. 🌡️ Set Comfort Temperature (21°C)");
            System.out.println("6. 💰 Set Eco Temperature (18°C)");
            System.out.println("7. ↩️ Back to Main Menu");

            int choice = getIntInput("Please enter your choice: ");

            switch (choice) {
                case 1:
                    turnOnAllLights();
                    break;
                case 2:
                    turnOffAllLights();
                    break;
                case 3:
                    lockAllDoors();
                    break;
                case 4:
                    unlockAllDoors();
                    break;
                case 5:
                    setComfortTemperature();
                    break;
                case 6:
                    setEcoTemperature();
                    break;
                case 7:
                    inQuickActions = false;
                    break;
                default:
                    System.out.println("❌ Invalid choice. Please try again.");
            }
        }
    }

    private void turnOnAllLights() {
        var groups = hub.getGroups();
        if (groups.containsKey("group1")) { // All Lights group
            hub.executeGroupCommand("group1", new TurnOnCommand());
            System.out.println("✅ All lights turned ON");
        } else {
            System.out.println("❌ No lights group found.");
        }
    }

    private void turnOffAllLights() {
        var groups = hub.getGroups();
        if (groups.containsKey("group1")) { // All Lights group
            hub.executeGroupCommand("group1", new TurnOffCommand());
            System.out.println("✅ All lights turned OFF");
        } else {
            System.out.println("❌ No lights group found.");
        }
    }

    private void lockAllDoors() {
        var groups = hub.getGroups();
        if (groups.containsKey("group4")) { // Doors group
            var doorGroup = groups.get("group4");
            for (Device device : doorGroup.getDevices()) {
                if (device instanceof SmartLock) {
                    ((SmartLock) device).lock();
                }
            }
            System.out.println("✅ All doors locked");
        } else {
            System.out.println("❌ No doors group found.");
        }
    }

    private void unlockAllDoors() {
        var groups = hub.getGroups();
        if (groups.containsKey("group4")) { // Doors group
            var doorGroup = groups.get("group4");
            for (Device device : doorGroup.getDevices()) {
                if (device instanceof SmartLock) {
                    ((SmartLock) device).unlock();
                }
            }
            System.out.println("✅ All doors unlocked");
        } else {
            System.out.println("❌ No doors group found.");
        }
    }

    private void setComfortTemperature() {
        var groups = hub.getGroups();
        // Apply to all thermostats
        List<Device> devices = hub.getAllDevices();
        for (Device device : devices) {
            if (device instanceof SmartThermostat) {
                ((SmartThermostat) device).setTemperature(21.0);
            }
        }
        System.out.println("✅ All thermostats set to comfort temperature (21°C)");
    }

    private void setEcoTemperature() {
        var groups = hub.getGroups();
        // Apply to all thermostats
        List<Device> devices = hub.getAllDevices();
        for (Device device : devices) {
            if (device instanceof SmartThermostat) {
                ((SmartThermostat) device).setTemperature(18.0);
            }
        }
        System.out.println("✅ All thermostats set to eco temperature (18°C)");
    }

    // Utility methods for input handling
    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid number.");
            }
        }
    }

    private double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid number.");
            }
        }
    }

    private String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private void pressAnyKeyToContinue() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }

    public static void main(String[] args) {
        SmartHomeApp app = new SmartHomeApp();
        app.start();
    }
}