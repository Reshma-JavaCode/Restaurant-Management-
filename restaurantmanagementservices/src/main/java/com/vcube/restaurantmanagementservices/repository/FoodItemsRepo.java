package com.vcube.restaurantmanagementservices.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.restaurantmanagementservices.model.FoodItems;

@Repository
public interface FoodItemsRepo extends JpaRepository<FoodItems,Integer>{

	public abstract List<FoodItems> findByRestaurantId(Integer id);
}
