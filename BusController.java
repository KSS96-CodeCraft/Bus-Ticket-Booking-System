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

import com.luminar.entity.Bus;
import com.luminar.service.BusService;
import com.luminar.service.BusTypeService;

@Controller
@RequestMapping("/bus")
public class BusController {

	@Autowired
	private BusService busService;

	@Autowired
	private BusTypeService busTypeService;

	@GetMapping("/busHome")
	public String showHomePage() {
		return "home";
	}

	@GetMapping
	public String listBuses(Model model) {
		model.addAttribute("buses", busService.findAllBuses());
		return "bus-list";
	}

	@GetMapping("/addBus")
	public String showAddBusForm(Model model) {
		model.addAttribute("bus", new Bus());
		model.addAttribute("busTypes", busTypeService.findAllBusTypes()); // Populate bus types
		return "bus-form"; // Ensure this matches your view name
	}

	@PostMapping("/saveBus")
	public String saveBus(@ModelAttribute Bus bus) {
		busService.saveBus(bus);
		return "redirect:/bus";
	}

	@GetMapping("/edit/{id}")
	public String showEditBusForm(@PathVariable Long id, Model model) {
		Optional<Bus> bus = busService.findBusById(id);
		if (bus.isPresent()) {
			model.addAttribute("bus", bus.get());
			model.addAttribute("busTypes", busTypeService.findAllBusTypes()); // Ensure busTypes is populated
			return "bus-form";
		} else {
			// Handle the case where the bus with the given ID does not exist
			return "redirect:/bus-form";
		}
	}

	@PostMapping("/updateBus")
	public String updateBus(@ModelAttribute Bus bus, Model model) {
		// Fetch the existing bus from the database
		Optional<Bus> existingBus = busService.findBusById(bus.getId());

		if (existingBus.isPresent()) {
			// Update the bus details
			Bus updatedBus = existingBus.get();
			updatedBus.setBusName(bus.getBusName());
			updatedBus.setBusNo(bus.getBusNo());
			updatedBus.setBusCompany(bus.getBusCompany());
			updatedBus.setMaxSeats(bus.getMaxSeats());
			updatedBus.setBusCode(bus.getBusCode());
			updatedBus.setBusType(bus.getBusType()); // Ensure busType is properly set

			// Save the updated bus
			busService.updateBus(updatedBus.getId(), updatedBus);

			// Add success message and updated bus to the model
			model.addAttribute("bus", updatedBus);
			model.addAttribute("success", "Bus updated successfully!");
		} else {
			// Handle the case where the bus is not found
			model.addAttribute("error", "Bus not found!");
		}

		// Return the view name (e.g., redirect to the bus list page)
		return "redirect:/bus";
	}

	@GetMapping("/delete/{id}")
	public String deleteBus(@PathVariable Long id) {
		busService.deleteBus(id);
		return "redirect:/bus";
	}
}
