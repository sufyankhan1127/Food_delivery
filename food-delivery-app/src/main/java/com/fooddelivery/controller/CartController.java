package com.fooddelivery.controller;

import com.fooddelivery.dto.CartDto;
import com.fooddelivery.service.CartService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model) {
        CartDto cart = cartService.getCart(session);
        model.addAttribute("cart", cart);
        return "cart/view";
    }

    @PostMapping("/cart/add")
    public String addToCart(@RequestParam Long menuItemId,
                            @RequestParam(defaultValue = "1") Integer quantity,
                            @RequestParam String redirect,
                            HttpSession session,
                            RedirectAttributes redirectAttributes) {
        try {
            cartService.addToCart(session, menuItemId, quantity);
            redirectAttributes.addFlashAttribute("cartMessage", "Item added to cart!");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("cartError", e.getMessage());
        }
        return "redirect:" + redirect;
    }

    @PostMapping("/cart/update")
    public String updateQuantity(@RequestParam Long menuItemId,
                                 @RequestParam Integer quantity,
                                 HttpSession session) {
        cartService.updateQuantity(session, menuItemId, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/cart/remove")
    public String removeItem(@RequestParam Long menuItemId, HttpSession session) {
        cartService.removeItem(session, menuItemId);
        return "redirect:/cart";
    }

    @PostMapping("/cart/clear")
    public String clearCart(HttpSession session) {
        cartService.clearCart(session);
        return "redirect:/cart";
    }
}