package com.example.demo.service;

import com.example.demo.factory.DroneFactory;
import com.example.demo.model.Drone;
import com.example.demo.observer.HealthMonitor;
import com.example.demo.repository.DroneRepository;
import com.example.demo.strategy.MissionContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Random;

@Service
public class DroneService {
    @Autowired private DroneRepository repo;
    @Autowired private HealthMonitor healthMonitor;
    private final Random random = new Random(); // For simulated movement

    public List<Drone> getAllDrones() { return repo.findAll(); }

    public boolean registerDrone(String id, String model, double battery) {
        if (repo.existsById(id)) return false; 
        Drone newDrone = DroneFactory.createDrone(id, model, battery);
        newDrone.setLocation("Base Station"); // Default location
        repo.save(newDrone);
        return true;
    }

    public void deleteDrone(String id) { repo.deleteById(id);
     }
    // NEW: Recharge or manually update battery
    public void updateBattery(String id, double newBattery) {
        Drone drone = repo.findById(id).orElse(null);
        if (drone != null) {
            drone.setBatteryLevel(newBattery);
            
            // Auto-fix status if it was dead and just got fully recharged
            if (newBattery > 25.0 && "Unavailable".equals(drone.getStatus())) {
                drone.setStatus("Available");
                drone.setCurrentMission("Awaiting Orders");
            }
            repo.save(drone);
        }
    }

    // Matches "Assign Mission", "Check Availability", and "Check Battery Level" Use Cases
    public boolean assignMission(String id, String missionType) {
        Drone drone = repo.findById(id).orElse(null);
        
        // Strict Validation
        if (drone == null) return false;
        if (!"Available".equalsIgnoreCase(drone.getStatus())) return false; // Must be available
        if (drone.getBatteryLevel() < 25.0) return false; // Must have sufficient battery

        drone.setStatus("In Mission"); // Locks the drone out of other assignments
        drone.setCurrentMission(MissionContext.getStrategy(missionType).execute());
        drone.setLocation("En Route");
        repo.save(drone);
        return true;
    }

    // Matches "Update Drone Status" Use Case
    public void updateStatus(String id, String newStatus) {
        Drone drone = repo.findById(id).orElse(null);
        if (drone != null) {
            drone.setStatus(newStatus);
            if ("Available".equalsIgnoreCase(newStatus)) {
                drone.setCurrentMission("Awaiting Orders");
                drone.setLocation("Base Station");
            }
            repo.save(drone);
        }
    
    }
     // NEW: Handle battery update requests from the UI
    
    // Matches "Track Drone Status", "Update Location", and "Handle Battery Low Alert" Use Cases
    @Scheduled(fixedRate = 3000) // Runs every 3 seconds
    public void autonomousSystemTick() {
        List<Drone> activeDrones = repo.findAll();

        for (Drone drone : activeDrones) {
            if ("In Mission".equalsIgnoreCase(drone.getStatus())) {
                // 1. Drain Battery
                double newBattery = Math.max(0, drone.getBatteryLevel() - 1.5);
                drone.setBatteryLevel(Math.round(newBattery * 10.0) / 10.0); // Keep to 1 decimal place

                // 2. Simulate Movement (Update Location Use Case)
                drone.setLocation("Sector " + (random.nextInt(9) + 1) + "-" + (char)(random.nextInt(5) + 'A'));

                // 3. Handle Battery Low Alert Use Case
                if (drone.getBatteryLevel() <= 20.0 && drone.getBatteryLevel() > 0) {
                    healthMonitor.onBatteryCritical(drone);
                    drone.setCurrentMission("WARNING: Low Power - Return to Base");
                }

                // 4. Emergency Landing
                if (drone.getBatteryLevel() <= 0) {
                    drone.setStatus("Unavailable");
                    drone.setCurrentMission("Emergency Landed");
                    drone.setLocation("Unknown Data");
                }
                repo.save(drone);
            }
        }
    }
    // NEW: Handle battery update requests from the UI
 
}