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

import com.luminar.entity.Droppings;
import com.luminar.service.DroppingsService;

@Controller
@RequestMapping("/dropping")
public class DroppingController {

    @Autowired
    private DroppingsService droppingsService; // Service for handling Droppings

    @GetMapping
    public String listDroppings(Model model) {
        model.addAttribute("droppings", droppingsService.findAllDroppings());
        return "droppings"; // Ensure you have this view (droppings.html)
    }

    @GetMapping("/addDropping")
    public String showAddDroppingForm(Model model) {
        model.addAttribute("droppings", new Droppings());
        return "droppings-form"; // Ensure you have this view (droppings-form.html)
    }

    @PostMapping("/saveDropping")
    public String saveDropping(@ModelAttribute Droppings droppings) {
        droppingsService.saveDroppings(droppings);
        return "redirect:/dropping";
    }

    @GetMapping("/edit/{id}")
    public String showEditDroppingForm(@PathVariable Long id, Model model) {
        Optional<Droppings> droppings = droppingsService.findDroppingsById(id);
        if (droppings.isPresent()) {
            model.addAttribute("droppings", droppings.get());
            return "droppings-form";
        } else {
            return "redirect:/dropping";
        }
    }

    @PostMapping("/updateDropping")
    public String updateDropping(@ModelAttribute Droppings droppings, Model model) {
        Optional<Droppings> existingDroppings = droppingsService.findDroppingsById(droppings.getDroppingId());

        if (existingDroppings.isPresent()) {
            Droppings updateDroppings = existingDroppings.get();
            updateDroppings.setDropping_point(droppings.getDropping_point()); // Ensure correct field names

            droppingsService.updateDroppings(updateDroppings.getDroppingId(), updateDroppings);

            model.addAttribute("droppings", updateDroppings);
            model.addAttribute("success", "Dropping point updated successfully!");
        } else {
            model.addAttribute("error", "Dropping point not found!");
        }
        return "redirect:/dropping";
    }

    @GetMapping("/delete/{id}")
    public String deleteDropping(@PathVariable Long id) {
        droppingsService.deleteDroppings(id);
        return "redirect:/dropping";
    }
}
