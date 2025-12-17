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

import com.luminar.entity.Cities;
import com.luminar.service.CitiesService;

@Controller
@RequestMapping("/city")
public class CitiesController {
	@Autowired
	private CitiesService citiesService;

	@GetMapping
	public String listCities(Model model) {
		model.addAttribute("cities", citiesService.findAllCities());
		return "cities";
	}

	@GetMapping("/addCity")
	public String showAddACityForm(Model model) {
		model.addAttribute("cities", new Cities());
		return "cities-form";
	}

	@PostMapping("/saveCity")
	public String saveCity(@ModelAttribute Cities cities) {
		citiesService.saveCities(cities);
		return "redirect:/city";
	}

	@GetMapping("/edit/{id}")
	public String showEditCityForm(@PathVariable Long id, Model model) {
		Optional<Cities> cities = citiesService.findCitiesById(id);
		if (cities.isPresent()) {
			model.addAttribute("cities", cities.get());
			return "cities-form";
		} else {
			return "redirect:/cities-form";
		}
	}

	@PostMapping("/updateCity")
	public String updateCity(@ModelAttribute Cities cities, Model model) {
		Optional<Cities> existingCities = citiesService.findCitiesById(cities.getId());

		if (existingCities.isPresent()) {
			Cities updateCities = existingCities.get();
			updateCities.setCityName(cities.getCityName());

			citiesService.updateCities(updateCities.getId(), updateCities);

			model.addAttribute("cities", updateCities);
			model.addAttribute("success", "city updated successfully!");
		} else {
			model.addAttribute("error", "Cities not found!");
		}
		return "redirect:/city";
	}

	@GetMapping("/delete/{id}")
	public String deleteCities(@PathVariable Long id) {
		citiesService.deleteCities(id);
		return "redirect:/city";
	}
}
