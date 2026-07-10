package com.fooddelivery.controller.admin;

import com.fooddelivery.entity.Restaurant;
import com.fooddelivery.service.RestaurantService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminRestaurantController {

    private final RestaurantService restaurantService;

    // Admin Dashboard
    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("restaurants", restaurantService.findAll());
        model.addAttribute("restaurantCount", restaurantService.findAll().size());
        return "admin/dashboard";
    }

    // List all restaurants
    @GetMapping("/restaurants")
    public String listRestaurants(Model model) {
        model.addAttribute("restaurants", restaurantService.findAll());
        return "admin/restaurants/list";
    }

    // Show create form
    @GetMapping("/restaurants/new")
    public String showCreateForm(Model model) {
        model.addAttribute("restaurant", new Restaurant());
        return "admin/restaurants/form";
    }

    // Create restaurant
    @PostMapping("/restaurants")
    public String createRestaurant(@Valid @ModelAttribute Restaurant restaurant,
                                   BindingResult result,
                                   RedirectAttributes redirectAttributes,
                                   Model model) {
        if (result.hasErrors()) {
            return "admin/restaurants/form";
        }
        restaurantService.createRestaurant(restaurant);
        redirectAttributes.addFlashAttribute("successMessage", "Restaurant created successfully!");
        return "redirect:/admin/restaurants";
    }

    // Show edit form
    @GetMapping("/restaurants/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("restaurant", restaurantService.findById(id));
        return "admin/restaurants/form";
    }

    // Update restaurant
    @PostMapping("/restaurants/{id}")
    public String updateRestaurant(@PathVariable Long id,
                                   @Valid @ModelAttribute Restaurant restaurant,
                                   BindingResult result,
                                   RedirectAttributes redirectAttributes,
                                   Model model) {
        if (result.hasErrors()) {
            restaurant.setId(id);
            return "admin/restaurants/form";
        }
        restaurantService.updateRestaurant(id, restaurant);
        redirectAttributes.addFlashAttribute("successMessage", "Restaurant updated successfully!");
        return "redirect:/admin/restaurants";
    }

    // Delete restaurant
    @PostMapping("/restaurants/{id}/delete")
    public String deleteRestaurant(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        restaurantService.deleteRestaurant(id);
        redirectAttributes.addFlashAttribute("successMessage", "Restaurant deleted successfully!");
        return "redirect:/admin/restaurants";
    }
}