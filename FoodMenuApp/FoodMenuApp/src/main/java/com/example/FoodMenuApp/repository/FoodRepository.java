package com.example.FoodMenuApp.repository;

import com.example.FoodMenuApp.Model.Food;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FoodRepository extends JpaRepository<Food,Long> {

    // Search by food name
    List<Food> findByNameContainingIgnoreCase(String name);
    // Filter by category
    List<Food> findByCategoryIgnoreCase(String category);
    // Available foods
    List<Food> findByAvailableTrue();

    List<Food> findBySpecialTrue();
    //Sort by price

    List<Food> findAllByOrderByPriceAsc();
    List<Food> findAllByOrderByPriceDesc();
}
