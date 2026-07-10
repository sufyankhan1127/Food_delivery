package com.fooddelivery.service;

import com.fooddelivery.entity.Restaurant;
import com.fooddelivery.repository.RestaurantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RestaurantService {

    private final RestaurantRepository restaurantRepository;

    @Transactional
    public Restaurant createRestaurant(Restaurant restaurant) {
        return restaurantRepository.save(restaurant);
    }

    @Transactional
    public Restaurant updateRestaurant(Long id, Restaurant updated) {
        Restaurant restaurant = findById(id);
        restaurant.setName(updated.getName());
        restaurant.setDescription(updated.getDescription());
        restaurant.setCuisineType(updated.getCuisineType());
        restaurant.setAddress(updated.getAddress());
        restaurant.setPhone(updated.getPhone());
        restaurant.setImageUrl(updated.getImageUrl());
        restaurant.setRating(updated.getRating());
        restaurant.setIsActive(updated.getIsActive());
        return restaurantRepository.save(restaurant);
    }

    @Transactional
    public void deleteRestaurant(Long id) {
        restaurantRepository.deleteById(id);
    }

    public Restaurant findById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Restaurant not found: " + id));
    }

    public List<Restaurant> findAllActive() {
        return restaurantRepository.findByIsActiveTrue();
    }

    public List<Restaurant> findAll() {
        return restaurantRepository.findAll();
    }

    public List<Restaurant> searchByCuisine(String cuisine) {
        return restaurantRepository.findByCuisineTypeIgnoreCaseAndIsActiveTrue(cuisine);
    }

    public List<Restaurant> searchByName(String name) {
        return restaurantRepository.findByNameContainingIgnoreCaseAndIsActiveTrue(name);
    }
}