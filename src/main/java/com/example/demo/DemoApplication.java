package com.example.demo;

import com.example.demo.service.DroneService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    // NEW: This automatically populates your inventory when the app starts!
    @Bean
    public CommandLineRunner loadInitialData(DroneService droneService) {
        return args -> {
            // Check if the inventory is empty before adding (prevents duplicates on restart)
            if (droneService.getAllDrones().isEmpty()) {
                System.out.println("Initializing Drone Inventory...");
                
                droneService.registerDrone("UAV-Alpha", "DJI Phantom", 100.0);
                droneService.registerDrone("UAV-Beta", "AeroVironment Puma", 85.0);
                droneService.registerDrone("UAV-Gamma", "DJI Phantom", 45.0); // Low battery test
                droneService.registerDrone("UAV-Delta", "AeroVironment Puma", 100.0);
                
                System.out.println("Inventory successfully populated with 4 drones!");
            }
        };
    }
}