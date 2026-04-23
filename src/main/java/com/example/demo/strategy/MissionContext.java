package com.example.demo.strategy;

// Notice the "public" keyword is back!
public class MissionContext {
    public static MissionStrategy getStrategy(String type) {
        if ("Delivery".equalsIgnoreCase(type)) return new DeliveryStrategy();
        return new SurveillanceStrategy();
    }
}