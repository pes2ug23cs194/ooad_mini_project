package com.example.demo.singleton;

public class FleetConfiguration {
    private static FleetConfiguration instance;
    private final String fleetName = "Sentinel V2X Fleet Command";

    private FleetConfiguration() {}

    public static synchronized FleetConfiguration getInstance() {
        if (instance == null) {
            instance = new FleetConfiguration();
        }
        return instance;
    }

    public String getFleetName() { return fleetName; }
}