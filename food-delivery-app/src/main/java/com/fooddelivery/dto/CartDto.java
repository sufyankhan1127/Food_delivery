package com.fooddelivery.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartDto {

    private Long restaurantId;
    private String restaurantName;
    private List<CartItemDto> items = new ArrayList<>();
    private BigDecimal totalAmount;
    private Integer totalItems;

    public void addItem(CartItemDto item) {
        // Check if item already exists
        for (CartItemDto existing : items) {
            if (existing.getMenuItemId().equals(item.getMenuItemId())) {
                existing.setQuantity(existing.getQuantity() + item.getQuantity());
                existing.setSubtotal(existing.getUnitPrice().multiply(BigDecimal.valueOf(existing.getQuantity())));
                recalculate();
                return;
            }
        }
        items.add(item);
        recalculate();
    }

    public void updateQuantity(Long menuItemId, Integer quantity) {
        items.removeIf(item -> {
            if (item.getMenuItemId().equals(menuItemId)) {
                if (quantity <= 0) return true;
                item.setQuantity(quantity);
                item.setSubtotal(item.getUnitPrice().multiply(BigDecimal.valueOf(quantity)));
                return false;
            }
            return false;
        });
        recalculate();
    }

    public void removeItem(Long menuItemId) {
        items.removeIf(item -> item.getMenuItemId().equals(menuItemId));
        recalculate();
    }

    public void clear() {
        items.clear();
        restaurantId = null;
        restaurantName = null;
        totalAmount = BigDecimal.ZERO;
        totalItems = 0;
    }

    public void recalculate() {
        totalAmount = items.stream()
                .map(CartItemDto::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        totalItems = items.stream()
                .mapToInt(CartItemDto::getQuantity)
                .sum();
    }
}