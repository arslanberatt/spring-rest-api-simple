package com.example.eaterapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.eaterapi.entity.Food;
import com.example.eaterapi.repository.FoodRepository;

@Service
public class FoodService {

    private final FoodRepository foodRepository;

    public FoodService(FoodRepository foodRepository) {
        this.foodRepository = foodRepository;
    }

    public Food createFoodService(Food food) {
        Food createdFood = foodRepository.save(food);
        return createdFood;
    }

    public List<Food> findAllService() {
        List<Food> all = foodRepository.findAll();
        return all;
    }

    public Food findByIdService(int id) {
        Food food = foodRepository.findById(id).orElse(null);
        return food;
    }

    public String deleteByIdService(int id) {
        Food food = foodRepository.findById(id).orElse(null);
        if (food != null) {
            foodRepository.delete(food);
            return "yemek deleted";
        }
        return "yemek not found";
    }

    public Food updateFoodService(int id, Food newFood) {
        Food oldFood = foodRepository.findById(id).orElse(null);
        if (oldFood != null) {
            oldFood.setFood(newFood.getFood());
            oldFood.setPrice(newFood.getPrice());
            oldFood.setRecipe(newFood.getRecipe());
            foodRepository.save(oldFood);
        }
        return oldFood;
    }

}
