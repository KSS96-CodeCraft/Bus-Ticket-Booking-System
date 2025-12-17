package com.luminar.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.luminar.entity.Driver;
import com.luminar.entity.DriverRole;
import com.luminar.service.DriverService;

@Controller
@RequestMapping("/driver")
public class DriverController {

    @Autowired
    private DriverService driverService;

    @GetMapping
    public String listDrivers(Model model) {
        model.addAttribute("drivers", driverService.findAllDrivers());
        return "driver-list"; // View name for listing drivers
    }

    @GetMapping("/addDriver")
    public String showAddDriverForm(Model model) {
        model.addAttribute("driver", new Driver());
        model.addAttribute("roles", DriverRole.values()); // To populate roles dropdown
        return "driver-form"; // View name for the add/edit form
    }

    @PostMapping("/saveDriver")
    public String saveDriver(@ModelAttribute Driver driver) {
        driverService.saveDriver(driver);
        return "redirect:/driver";
    }

    @GetMapping("/edit/{id}")
    public String showEditDriverForm(@PathVariable Long id, Model model) {
        Optional<Driver> driver = driverService.findDriverById(id);
        if (driver.isPresent()) {
            model.addAttribute("driver", driver.get());
            model.addAttribute("roles", DriverRole.values()); // To populate roles dropdown
            return "driver-form";
        } else {
            return "redirect:/driver";
        }
    }

    @PostMapping("/updateDriver")
    public String updateDriver(@ModelAttribute Driver driver) {
        driverService.updateDriver(driver.getId(), driver);
        return "redirect:/driver";
    }

    @GetMapping("/delete/{id}")
    public String deleteDriver(@PathVariable Long id) {
        driverService.deleteDriver(id);
        return "redirect:/driver";
    }
}
