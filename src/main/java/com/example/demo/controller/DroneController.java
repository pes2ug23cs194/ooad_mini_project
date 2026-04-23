package com.example.demo.controller;

import com.example.demo.service.DroneService;
import com.example.demo.singleton.FleetConfiguration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class DroneController {
    @Autowired private DroneService droneService;

    @GetMapping("/")
    public String dashboard(Model model) {
        model.addAttribute("drones", droneService.getAllDrones());
        model.addAttribute("fleetName", FleetConfiguration.getInstance().getFleetName());
        return "index";
    }

    @PostMapping("/add")
    public String addDrone(@RequestParam String id, @RequestParam String model, @RequestParam double battery) {
        droneService.registerDrone(id, model, battery);
        return "redirect:/";
    }

    @PostMapping("/assign")
    public String assignMission(@RequestParam String id, @RequestParam String missionType, RedirectAttributes redirectAttrs) {
        boolean success = droneService.assignMission(id, missionType);
        if (!success) {
            redirectAttrs.addFlashAttribute("error", "Cannot deploy " + id + ": It is either unavailable or has low battery.");
        }
        return "redirect:/";
    }
    @PostMapping("/complete")
    public String completeMission(@RequestParam String id, RedirectAttributes redirectAttrs) {
        droneService.updateStatus(id, "Available");
        redirectAttrs.addFlashAttribute("success", "Drone " + id + " has successfully completed its mission and returned to base.");
        return "redirect:/";
    }
    // NEW: Handle battery update requests from the UI
    @PostMapping("/battery")
    public String updateBattery(@RequestParam String id, @RequestParam double batteryLevel, RedirectAttributes redirectAttrs) {
        droneService.updateBattery(id, batteryLevel);
        redirectAttrs.addFlashAttribute("success", "Battery for " + id + " successfully updated to " + batteryLevel + "%.");
        return "redirect:/";
    }

    @PostMapping("/status")
    public String updateStatus(@RequestParam String id, @RequestParam String status) {
        droneService.updateStatus(id, status);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteDrone(@PathVariable String id) {
        droneService.deleteDrone(id);
        return "redirect:/";
    }
}