package com.vcube.restaurantmanagementservices.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.vcube.restaurantmanagementservices.exception.RestaurantNotFoundException;
import com.vcube.restaurantmanagementservices.model.Restaurant;
import com.vcube.restaurantmanagementservices.repository.RestaurantRepo;

@Service
public class RestaurantService {

	@Autowired
	RestaurantRepo restRepo;
	
	public Restaurant createRestaurant(Restaurant r)
	{
		if(r.getName()==null || r.getName().isBlank())
			 throw new IllegalArgumentException("Restaurant name cannot be empty or null");
		
		return restRepo.save(r);
	}
	
	public List<Restaurant> getAllRestaurants()
	{
		return restRepo.findAll();
	}
	
	public Restaurant updateRestaurant(Restaurant r,Integer id)
	{
		Restaurant rFromDB= restRepo.findById(id).get();
		
		rFromDB.setName(r.getName());
		
		return restRepo.save(rFromDB);
	}
	
	public Restaurant getRestaurantById(Integer id)
	{
		return restRepo.findById(id).orElseThrow(()->new RestaurantNotFoundException("Restaurant not found with id: "+ id));
	}
	
}
