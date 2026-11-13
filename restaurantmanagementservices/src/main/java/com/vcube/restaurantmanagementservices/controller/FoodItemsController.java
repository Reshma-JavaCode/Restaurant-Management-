package com.vcube.restaurantmanagementservices.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.restaurantmanagementservices.model.FoodItems;
import com.vcube.restaurantmanagementservices.service.FoodItemsService;


//http://localhost:7273/swagger-ui/index.html

@RestController
@RequestMapping("/fooditems")
public class FoodItemsController {
	
	@Autowired
	FoodItemsService fiService;
	
	@PostMapping("/createFoodItems")
	public FoodItems createFoodItems(@RequestBody FoodItems fi)
	{
		return fiService.createFoodItems(fi);
	}
	
	@GetMapping("/getAllFoodItems")
	public List<FoodItems> getAllFoodItems()
	{
		return fiService.getAllFoodItems();
	}
	
	@GetMapping("/getFoodItemsByRestaurantID/{id}")
	public List<FoodItems> getFoodItemsByRestaurantID(@PathVariable Integer id)
	{
		return fiService.getFoodItemsById(id);
	}
	
	@PutMapping("/updateFoodItems/{id}")
	public FoodItems updateFoodItems(@RequestBody FoodItems fi,@PathVariable Integer id)
	{
		return fiService.updateFoodItems(fi, id);
	}

	@DeleteMapping("/deleteFoodItems/{id}")
	public String deleteFoodItem(@PathVariable Integer id)
	{
		fiService.deleteFoodItems(id);
		return "Delete "+id+" successfully";
	}
	
	@PatchMapping("/updateFoodItemPrice/{id}")
	public FoodItems updateFoodItemPrice(@PathVariable Integer id,@RequestBody Double price)
	{
		return fiService.updateFoodItemPrice(id, price);
	}
}
