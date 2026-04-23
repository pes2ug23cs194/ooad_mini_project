package com.example.demo.factory;
import com.example.demo.model.Drone;

public class DroneFactory {
    public static Drone createDrone(String id, String model, double battery) {
        Drone drone = new Drone();
        drone.setId(id);
        drone.setModel(model);
        drone.setBatteryLevel(battery);
        drone.setStatus("Available");
        drone.setCurrentMission("Awaiting Orders");
        return drone;
    }
}