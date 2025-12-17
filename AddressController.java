package com.luminar.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.luminar.entity.Address;
import com.luminar.entity.Cities;
import com.luminar.service.AddressService;
import com.luminar.service.CitiesService;

@Controller
@RequestMapping("/address")
public class AddressController {
	@Autowired
	private AddressService addressService;

	@Autowired
	private CitiesService citiesService;

	@GetMapping
	public String listAddresses(Model model) {
		model.addAttribute("address", addressService.findAllAddresses());
		return "address";
	}

	@GetMapping("/addAddress")
	public String showAddAddressForm(Model model) {
		model.addAttribute("address", new Address());
		// List<Cities> citiesList = citiesService.findAllCities();
		model.addAttribute("cities", citiesService.findAllCities());
		return "address-form";
	}

	@PostMapping("/saveAddress")
	public String saveAddress(@ModelAttribute Address address) {
		System.out.println("Received address ID: " + address.getAddressId());
		System.out.println("Address received: " + address.getAddress());
		addressService.saveAddress(address);
		return "redirect:/address";
	}

	@GetMapping("/edit/{id}")
	public String showEditAddressForm(@PathVariable Long id, Model model) {
		Optional<Address> address = addressService.findAddressById(id);
		if (address.isPresent()) {
			model.addAttribute("address", address.get());
			model.addAttribute("cities", citiesService.findAllCities());
			return "address-form";
		} else {
			return "redirect:/address-form";
		}
	}

	@PostMapping("/updateAddress")
	public String updateAddress(@ModelAttribute Address address, Model model) {
		Optional<Address> existingAddress = addressService.findAddressById(address.getAddressId());

		if (existingAddress.isPresent()) {
			Address updateAddress = existingAddress.get();
			updateAddress.setAddress(address.getAddress());
			updateAddress.setCities(address.getCities());

			addressService.updateAddress(updateAddress.getAddressId(), updateAddress);

			model.addAttribute("address", updateAddress);
			model.addAttribute("success", "Address updated successfully!");
		} else {
			model.addAttribute("error", "Address not found!");
		}
		return "redirect:/address";
	}

}
