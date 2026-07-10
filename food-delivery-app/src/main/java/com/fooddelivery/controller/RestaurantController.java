package com.fooddelivery.controller;

import com.fooddelivery.service.MenuItemService;
import com.fooddelivery.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class RestaurantController {

    private final RestaurantService restaurantService;
    private final MenuItemService menuItemService;

    // Public restaurant listing
    @GetMapping("/restaurants")
    public String listRestaurants(@RequestParam(required = false) String cuisine,
                                  @RequestParam(required = false) String search,
                                  Model model) {
        if (cuisine != null && !cuisine.isEmpty()) {
            model.addAttribute("restaurants", restaurantService.searchByCuisine(cuisine));
            model.addAttribute("filter", "Cuisine: " + cuisine);
        } else if (search != null && !search.isEmpty()) {
            model.addAttribute("restaurants", restaurantService.searchByName(search));
            model.addAttribute("filter", "Search: " + search);
        } else {
            model.addAttribute("restaurants", restaurantService.findAllActive());
        }
        return "restaurants/list";
    }

    // View restaurant menu (public)
    @GetMapping("/restaurants/{id}")
    public String viewRestaurant(@PathVariable Long id, Model model) {
        model.addAttribute("restaurant", restaurantService.findById(id));
        model.addAttribute("menuItems", menuItemService.findAvailableByRestaurantId(id));
        return "restaurants/detail";
    }
}