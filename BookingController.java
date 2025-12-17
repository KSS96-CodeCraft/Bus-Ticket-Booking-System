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

import com.luminar.entity.Booking;
import com.luminar.service.BookingService;
import com.luminar.service.RouteService;
import com.luminar.service.UserService; 

@Controller
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private RouteService routeService;

    @Autowired
    private UserService userService;  

    @GetMapping
    public String listBookings(Model model) {
        model.addAttribute("bookings", bookingService.findAllBookings());
        return "booking-list"; // View name for listing bookings
    }

    @GetMapping("/addBooking")
    public String showAddBookingForm(Model model) {
        model.addAttribute("booking", new Booking());
        model.addAttribute("routes", routeService.findAllRoutes()); // Populate routes
        model.addAttribute("users", userService.findAllUsers());   // Populate users
        return "booking-form"; 
    }

    @PostMapping("/saveBooking")
    public String saveBooking(@ModelAttribute Booking booking) {
        bookingService.saveBooking(booking);
        return "redirect:/booking";
    }

    @GetMapping("/edit/{id}")
    public String showEditBookingForm(@PathVariable Long id, Model model) {
        Optional<Booking> booking = bookingService.findBookingById(id);
        if (booking.isPresent()) {
            model.addAttribute("booking", booking.get());
            model.addAttribute("routes", routeService.findAllRoutes()); // Populate routes
            model.addAttribute("users", userService.findAllUsers());   // Populate users
            return "booking-form";
        } else {
            return "redirect:/booking";
        }
    }

    @PostMapping("/updateBooking")
    public String updateBooking(@ModelAttribute Booking booking) {
        bookingService.updateBooking(booking.getId(), booking);
        return "redirect:/booking";
    }

    @GetMapping("/delete/{id}")
    public String deleteBooking(@PathVariable Long id) {
        bookingService.deleteBooking(id);
        return "redirect:/booking";
    }
}
