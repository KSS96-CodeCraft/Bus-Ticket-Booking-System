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

import com.luminar.entity.Boardings;
import com.luminar.service.BoardingsService;


 
@Controller
@RequestMapping("/boarding")
public class BoardingsController {
	@Autowired
	private BoardingsService boardingsService;

	@GetMapping
	public String listBoardings(Model model) {
		model.addAttribute("boardings", boardingsService.findAllBoardings());
		return "boardings";
	}

	@GetMapping("/addBoarding")
	public String showAddBoardingForm(Model model) {
		model.addAttribute("boardings", new Boardings());
		return "boardings-form";
	}

	@PostMapping("/saveBoarding")
	public String saveBoarding(@ModelAttribute Boardings boardings) {
		boardingsService.saveBoardings(boardings);
		return "redirect:/boarding";
	}

	@GetMapping("/edit/{id}")
	public String showEditBoardingForm(@PathVariable Long id, Model model) {
		Optional<Boardings> boardings = boardingsService.findBoardingsById(id);
		if (boardings.isPresent()) {
			model.addAttribute("boardings", boardings.get());
			return "boardings-form";
		} else {
			return "redirect:/boardings-form";
		}
	}

	@PostMapping("/updateBoarding")
	public String updateBoarding(@ModelAttribute Boardings boardings, Model model) {
		Optional<Boardings> existingBoardings = boardingsService.findBoardingsById(boardings.getBoardingId());

		if (existingBoardings.isPresent()) {
			Boardings updateBoardings = existingBoardings.get();
			updateBoardings.setBoarding_point(boardings.getBoarding_point());

			boardingsService.updateBoardings(updateBoardings.getBoardingId(), updateBoardings);

			model.addAttribute("boardings", updateBoardings);
			model.addAttribute("success", "boarding point updated successfully!");
		} else {
			model.addAttribute("error", "boarding point not found!");
		}
		return "redirect:/boarding";
	}

	@GetMapping("/delete/{id}")
	public String deleteBoarding(@PathVariable Long id) {
		boardingsService.deleteBoardings(id);
		return "redirect:/boarding";
	}
}
