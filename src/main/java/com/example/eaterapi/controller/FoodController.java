package com.example.eaterapi.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.example.eaterapi.entity.Food;
import com.example.eaterapi.service.FoodService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/food")
public class FoodController {

    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @PostMapping("/create")
    public ResponseEntity<Food> createFood(@RequestBody Food food) {
        Food createdFood = foodService.createFoodService(food);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdFood);
    }

    @GetMapping
    public ResponseEntity<List<Food>> findAll() {
        List<Food> allFoods = foodService.findAllService();
        return ResponseEntity.status(HttpStatus.OK).body(allFoods);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Food> findById(@PathVariable int id) {
        Food food = foodService.findByIdService(id);
        return ResponseEntity.status(HttpStatus.OK).body(food);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteById(@PathVariable int id) {
        String s = foodService.deleteByIdService(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(s);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Food> updateFoodById(@PathVariable int id, @RequestBody Food newFood) {
        Food food = foodService.updateFoodService(id, newFood);
        return ResponseEntity.status(HttpStatus.OK).body(food);
    }

}
