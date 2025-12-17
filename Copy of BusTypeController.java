package com.luminar.controller;

import com.luminar.entity.BusType;
import com.luminar.service.BusTypeService;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/busType")
public class BusTypeController {

	@Autowired
	private BusTypeService busTypeService;

	@GetMapping
	public String listBusTypes(Model model) {
		model.addAttribute("busTypes", busTypeService.findAllBusTypes());
		return "bus-type-list"; // Ensure this matches your view name
	}

	@GetMapping("/addBusType")
	public String showAddBusTypeForm(Model model) {
		model.addAttribute("busType", new BusType());
		return "bus-type-form";
	}

	@PostMapping("/saveBusType")
	public String saveBusType(@ModelAttribute BusType busType) {
		busTypeService.saveBusType(busType);
		return "redirect:/busType";
	}

	// Method to show the form for editing a BusType
	@GetMapping("/edit/{id}")
	public String showEditBusTypeForm(@PathVariable Long id, Model model) {
		Optional<BusType> busType = busTypeService.findBusTypeById(id);
		if (busType.isPresent()) {
			model.addAttribute("busType", busType.get());
			return "bus-type-form"; // The form where you edit the bus type
		} else {
			model.addAttribute("error", "BusType not found!");
			return "redirect:/busType"; // Redirect to the list page or error page
		}
	}

	// Method to handle the form submission for updating a BusType
	@PostMapping("/updateBusType")
	public String updateBusType(@ModelAttribute BusType busType, Model model) {
		// Fetch the existing BusType from the database
		Optional<BusType> existingBusType = busTypeService.findBusTypeById(busType.getId());

		if (existingBusType.isPresent()) {
			// Update the BusType details
			BusType updatedBusType = existingBusType.get();
			updatedBusType.setBusName(busType.getBusName());
			// Set other fields as needed

			// Save the updated BusType
			busTypeService.updateBusType(updatedBusType.getId(), updatedBusType);

			// Add success message and updated BusType to the model
			model.addAttribute("busType", updatedBusType);
			model.addAttribute("success", "BusType updated successfully!");
		} else {
			// Handle the case where the BusType is not found
			model.addAttribute("error", "BusType not found!");
		}

		// Redirect to the BusType list page or the updated BusType page
		return "redirect:/busType";
	}

	@GetMapping("/delete/{id}")
	public String deleteBusType(@PathVariable Long id) {
		busTypeService.deleteBusType(id);
		return "redirect:/busType";
	}
}
