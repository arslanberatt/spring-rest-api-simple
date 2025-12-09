package com.example.eaterapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.eaterapi.entity.Food;

public interface FoodRepository extends JpaRepository<Food, Integer> {

}
