package com.vcube.restaurantmanagementservices.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.vcube.restaurantmanagementservices.exception.FoodItemNotFoundException;
import com.vcube.restaurantmanagementservices.exception.IllegalArgumentException;
import com.vcube.restaurantmanagementservices.model.FoodItems;
import com.vcube.restaurantmanagementservices.repository.FoodItemsRepo;

@Service
public class FoodItemsService {

	@Autowired
	FoodItemsRepo foodItemsRepo;
	
	public FoodItems createFoodItems(FoodItems fi)
	{
		if(fi==null || (fi.getName()==null || fi.getName().isBlank()) || fi.getPrice()<=0 || fi.getRestaurant()==null )
			throw new IllegalArgumentException("Food Item cannot be empty or null");
		
		return foodItemsRepo.save(fi);
	}
	
	public List<FoodItems> getAllFoodItems()
	{
		return foodItemsRepo.findAll();
	}
	
	public FoodItems updateFoodItems(FoodItems fi,Integer id)
	{
		//FoodItems fiFromDb= foodItemsRepo.findById(id).get();
		FoodItems fiFromDb= foodItemsRepo.findById(id).orElseThrow(()-> new FoodItemNotFoundException("Food item not found with id: " + id));
		
		fiFromDb.setName(fi.getName());
		fiFromDb.setPrice(fi.getPrice());
		fiFromDb.setRestaurant(fi.getRestaurant());
		
		return foodItemsRepo.save(fiFromDb);
	}
	
	public void deleteFoodItems(Integer id)
	{
		FoodItems fiFromDb= foodItemsRepo.findById(id).orElseThrow(()-> new FoodItemNotFoundException("Food item not found with id: " + id));
		
		foodItemsRepo.delete(fiFromDb);
		
		//foodItemsRepo.deleteById(id);
	}
	
	public List<FoodItems> getFoodItemsById(Integer id)
	{
		return foodItemsRepo.findByRestaurantId(id);
	}
	
	//Update only price:- Patch method(Partial updation)
	public FoodItems updateFoodItemPrice(Integer id,Double price)
	{
		FoodItems fiFromDb= foodItemsRepo.findById(id).orElseThrow(()->new FoodItemNotFoundException("Food item not found with id= "+id));
		
		fiFromDb.setPrice(price);
		
		return foodItemsRepo.save(fiFromDb);
	}
}
