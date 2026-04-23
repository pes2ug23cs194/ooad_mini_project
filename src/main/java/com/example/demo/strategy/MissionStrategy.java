package com.example.demo.strategy;

public interface MissionStrategy {
    String execute();
}

class DeliveryStrategy implements MissionStrategy {
    public String execute() { return "Executing Delivery Drop..."; }
}

class SurveillanceStrategy implements MissionStrategy {
    public String execute() { return "Executing Sector Surveillance..."; }
}