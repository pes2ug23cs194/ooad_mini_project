package com.example.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "drones")
public class Drone {
    @Id
    private String id;
    private String model;
    private String status; 
    private double batteryLevel;
    private String currentMission;
    private String location; // NEW: To satisfy the "Update Location" Use Case

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getBatteryLevel() { return batteryLevel; }
    public void setBatteryLevel(double batteryLevel) { this.batteryLevel = batteryLevel; }
    public String getCurrentMission() { return currentMission; }
    public void setCurrentMission(String currentMission) { this.currentMission = currentMission; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}