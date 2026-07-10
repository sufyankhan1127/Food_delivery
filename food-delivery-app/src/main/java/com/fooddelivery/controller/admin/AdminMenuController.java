package com.fooddelivery.controller.admin;

import com.fooddelivery.entity.MenuItem;
import com.fooddelivery.entity.Restaurant;
import com.fooddelivery.service.MenuItemService;
import com.fooddelivery.service.RestaurantService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;

@Controller
@RequestMapping("/admin/restaurants/{restaurantId}")
@RequiredArgsConstructor
public class AdminMenuController {

    private final RestaurantService restaurantService;
    private final MenuItemService menuItemService;

    // View restaurant menu (admin)
    @GetMapping("/menu")
    public String viewMenu(@PathVariable Long restaurantId, Model model) {
        Restaurant restaurant = restaurantService.findById(restaurantId);
        model.addAttribute("restaurant", restaurant);
        model.addAttribute("menuItems", menuItemService.findByRestaurantId(restaurantId));
        return "admin/menu/list";
    }

    // Show add menu item form
    @GetMapping("/menu/new")
    public String showAddMenuItemForm(@PathVariable Long restaurantId, Model model) {
        model.addAttribute("restaurantId", restaurantId);
        model.addAttribute("menuItem", new MenuItem());
        return "admin/menu/form";
    }

    // Add menu item
    @PostMapping("/menu")
    public String addMenuItem(@PathVariable Long restaurantId,
                              @ModelAttribute MenuItem menuItem,
                              RedirectAttributes redirectAttributes) {
        menuItemService.createMenuItem(restaurantId, menuItem);
        redirectAttributes.addFlashAttribute("successMessage", "Menu item added successfully!");
        return "redirect:/admin/restaurants/" + restaurantId + "/menu";
    }

    // Show edit menu item form
    @GetMapping("/menu/{menuItemId}/edit")
    public String showEditMenuItemForm(@PathVariable Long restaurantId,
                                       @PathVariable Long menuItemId,
                                       Model model) {
        model.addAttribute("restaurantId", restaurantId);
        model.addAttribute("menuItem", menuItemService.findById(menuItemId));
        return "admin/menu/form";
    }

    // Update menu item
    @PostMapping("/menu/{menuItemId}")
    public String updateMenuItem(@PathVariable Long restaurantId,
                                 @PathVariable Long menuItemId,
                                 @ModelAttribute MenuItem menuItem,
                                 RedirectAttributes redirectAttributes) {
        menuItemService.updateMenuItem(menuItemId, menuItem);
        redirectAttributes.addFlashAttribute("successMessage", "Menu item updated successfully!");
        return "redirect:/admin/restaurants/" + restaurantId + "/menu";
    }

    // Delete menu item
    @PostMapping("/menu/{menuItemId}/delete")
    public String deleteMenuItem(@PathVariable Long restaurantId,
                                 @PathVariable Long menuItemId,
                                 RedirectAttributes redirectAttributes) {
        menuItemService.deleteMenuItem(menuItemId);
        redirectAttributes.addFlashAttribute("successMessage", "Menu item deleted successfully!");
        return "redirect:/admin/restaurants/" + restaurantId + "/menu";
    }
}