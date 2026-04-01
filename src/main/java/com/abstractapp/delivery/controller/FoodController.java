package com.abstractapp.delivery.controller;

import com.abstractapp.delivery.model.FoodItem;
import com.abstractapp.delivery.repository.FoodItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/foods")
public class FoodController {

    @Autowired
    private FoodItemRepository foodItemRepository;

    @GetMapping
    public List<FoodItem> getAllFoodItems() {
        return foodItemRepository.findAll();
    }

    @GetMapping("/{id}")
    public FoodItem getFoodItemById(@PathVariable Long id) {
        return foodItemRepository.findById(id).orElseThrow(() -> new RuntimeException("Food item not found"));
    }

    @GetMapping("/restaurant/{restaurantId}")
    public List<FoodItem> getFoodsByRestaurant(@PathVariable Long restaurantId) {
        return foodItemRepository.findByRestaurantId(restaurantId);
    }
}
