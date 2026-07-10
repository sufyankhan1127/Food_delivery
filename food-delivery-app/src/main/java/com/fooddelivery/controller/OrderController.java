package com.fooddelivery.controller;

import com.fooddelivery.dto.CartDto;
import com.fooddelivery.entity.Order;
import com.fooddelivery.service.CartService;
import com.fooddelivery.service.OrderService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;

    @GetMapping("/checkout")
    public String checkoutPage(HttpSession session, Model model) {
        CartDto cart = cartService.getCart(session);
        if (cart.getItems().isEmpty()) {
            return "redirect:/cart";
        }
        model.addAttribute("cart", cart);
        return "order/checkout";
    }

    @PostMapping("/checkout")
    public String placeOrder(@RequestParam String deliveryAddress,
                             @RequestParam String phone,
                             @RequestParam(required = false) String notes,
                             HttpSession session,
                             Authentication authentication,
                             RedirectAttributes redirectAttributes) {
        CartDto cart = cartService.getCart(session);
        if (cart.getItems().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "Your cart is empty!");
            return "redirect:/cart";
        }

        try {
            Order order = orderService.placeOrder(authentication.getName(), cart, deliveryAddress, phone, notes);
            cartService.clearCart(session);
            redirectAttributes.addFlashAttribute("orderId", order.getId());
            return "redirect:/order/confirmation";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Failed to place order: " + e.getMessage());
            return "redirect:/checkout";
        }
    }

    @GetMapping("/order/confirmation")
    public String orderConfirmation(@ModelAttribute("orderId") Long orderId, Model model) {
        if (orderId == null) {
            return "redirect:/";
        }
        model.addAttribute("order", orderService.getOrderById(orderId));
        return "order/confirmation";
    }

    @GetMapping("/orders")
    public String orderHistory(Authentication authentication, Model model) {
        model.addAttribute("orders", orderService.getUserOrders(authentication.getName()));
        return "order/history";
    }

    @GetMapping("/orders/{id}")
    public String orderDetail(@PathVariable Long id, Model model) {
        model.addAttribute("order", orderService.getOrderById(id));
        return "order/detail";
    }
}