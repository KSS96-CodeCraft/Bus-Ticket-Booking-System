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

import com.luminar.entity.Services;
import com.luminar.service.BusService;
import com.luminar.service.ServicesService;

@Controller
@RequestMapping("/service")
public class ServicesController {

	@Autowired
	BusService busService;

	@Autowired
	ServicesService servicesService;

	@GetMapping
	public String listServices(Model model) {
		model.addAttribute("service", servicesService.findAllServices());
		return "service-list";
	}

	@GetMapping("addService")
	public String showAddServiceForm(Model model) {
		model.addAttribute("service", new Services());
		model.addAttribute("bus", busService.findAllBuses());
		return "service-form";
	}

	@PostMapping("/saveService")
	public String saveService(@ModelAttribute Services service,Model model) {
		 try {
		        servicesService.saveService(service);
		    } catch (Exception e) {
		        model.addAttribute("error", "Failed to save service: " + e.getMessage());
		        return "service-form"; // Return to the form view with error
		    }
		    return "redirect:/service";
	}

	@GetMapping("/edit/{id}")
	public String editService(@PathVariable Long id, Model model) {
		Optional<Services> services = servicesService.findServiceById(id);
		if (services.isPresent()) {
			model.addAttribute("service", new Services());
			model.addAttribute("bus", busService.findAllBuses());
		}
		return "service-form";
	}

	@PostMapping("/updateService")
	public String updateService(@ModelAttribute Services services, Model model) {
		Optional<Services> existingService = servicesService.findServiceById(services.getServiceId());
		if (existingService.isPresent()) {
			Services updateService = existingService.get();
			updateService.setServices(services.getServices());
			updateService.setBus(services.getBus());
			servicesService.updateService(updateService.getServiceId(), updateService);
			model.addAttribute(updateService);
			model.addAttribute("success", "Service updated successfully!");
		} else {
			model.addAttribute("error", "Service not found!");
		}
		return "redirect:/service";
	}

	@GetMapping("/delete/{id}")
	public String deleteService(@PathVariable Long id, Model model) {
		servicesService.deleteService(id);
		return "redirect:/service";
	}
}
