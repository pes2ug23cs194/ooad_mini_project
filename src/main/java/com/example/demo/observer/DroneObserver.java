package com.example.demo.observer;
import com.example.demo.model.Drone;

public interface DroneObserver {
    void onBatteryCritical(Drone drone);
}

