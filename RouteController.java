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

import com.luminar.entity.Route;
import com.luminar.service.RouteService;

@Controller
@RequestMapping("/route")
public class RouteController {

    @Autowired
    private RouteService routeService;

    @GetMapping
    public String listRoutes(Model model) {
        model.addAttribute("routes", routeService.findAllRoutes());
        return "routes-list"; // Make sure you have this view (routes-list.html)
    }

    @GetMapping("/addRoute")
    public String showAddRouteForm(Model model) {
        model.addAttribute("route", new Route());
        return "route-form"; // Make sure you have this view (route-form.html)
    }

    @PostMapping("/saveRoute")
    public String saveRoute(@ModelAttribute Route route) {
        routeService.saveRoute(route);
        return "redirect:/route";
    }

    @GetMapping("/edit/{id}")
    public String showEditRouteForm(@PathVariable Long id, Model model) {
        Optional<Route> route = routeService.findRouteById(id);
        if (route.isPresent()) {
            model.addAttribute("route", route.get());
            return "route-form";
        } else {
            return "redirect:/route";
        }
    }

    @PostMapping("/updateRoute")
    public String updateRoute(@ModelAttribute Route route) {
        routeService.updateRoute(route.getRouteId(), route);
        return "redirect:/route";
    }

    @GetMapping("/delete/{id}")
    public String deleteRoute(@PathVariable Long id) {
        routeService.deleteRoute(id);
        return "redirect:/route";
    }
}
