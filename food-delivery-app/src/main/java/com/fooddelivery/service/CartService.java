package com.fooddelivery.service;

import com.fooddelivery.dto.CartDto;
import com.fooddelivery.dto.CartItemDto;
import com.fooddelivery.entity.MenuItem;
import com.fooddelivery.entity.Restaurant;
import com.fooddelivery.repository.MenuItemRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CartService {

    private static final String CART_SESSION_KEY = "cart";
    private final MenuItemRepository menuItemRepository;

    public CartDto getCart(HttpSession session) {
        CartDto cart = (CartDto) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new CartDto();
            cart.setTotalAmount(BigDecimal.ZERO);
            cart.setTotalItems(0);
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    public void addToCart(HttpSession session, Long menuItemId, Integer quantity) {
        CartDto cart = getCart(session);
        MenuItem menuItem = menuItemRepository.findById(menuItemId)
                .orElseThrow(() -> new IllegalArgumentException("Menu item not found"));

        Restaurant restaurant = menuItem.getRestaurant();

        // If cart has items from different restaurant, clear it
        if (cart.getRestaurantId() != null && !cart.getRestaurantId().equals(restaurant.getId())) {
            cart.clear();
        }

        cart.setRestaurantId(restaurant.getId());
        cart.setRestaurantName(restaurant.getName());

        CartItemDto cartItem = CartItemDto.builder()
                .menuItemId(menuItem.getId())
                .restaurantId(restaurant.getId())
                .itemName(menuItem.getName())
                .itemDescription(menuItem.getDescription())
                .unitPrice(menuItem.getPrice())
                .imageUrl(menuItem.getImageUrl())
                .quantity(quantity)
                .subtotal(menuItem.getPrice().multiply(BigDecimal.valueOf(quantity)))
                .build();

        cart.addItem(cartItem);
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    public void updateQuantity(HttpSession session, Long menuItemId, Integer quantity) {
        CartDto cart = getCart(session);
        cart.updateQuantity(menuItemId, quantity);
        if (cart.getItems().isEmpty()) {
            cart.clear();
        }
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    public void removeItem(HttpSession session, Long menuItemId) {
        CartDto cart = getCart(session);
        cart.removeItem(menuItemId);
        if (cart.getItems().isEmpty()) {
            cart.clear();
        }
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    public void clearCart(HttpSession session) {
        CartDto cart = getCart(session);
        cart.clear();
        session.setAttribute(CART_SESSION_KEY, cart);
    }
}