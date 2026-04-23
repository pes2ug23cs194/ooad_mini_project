package com.example.demo.observer;
import com.example.demo.model.Drone;
import org.springframework.stereotype.Component;

@Component
public class HealthMonitor implements DroneObserver {
    @Override
    public void onBatteryCritical(Drone drone) {
        System.out.println("CRITICAL ALERT: Drone " + drone.getId() + " battery low. Forcing maintenance mode.");
    }
}