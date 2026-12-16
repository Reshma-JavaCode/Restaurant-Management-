package com.vcube.restaurantmanagementservices.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.vcube.restaurantmanagementservices.model.Restaurant;
import com.vcube.restaurantmanagementservices.service.RestaurantService;


@RestController
@RequestMapping("/restaurant")
public class RestaurantController {

	@Autowired
	RestaurantService restService;
	
	@PostMapping("/createRestaurantInfo")
	Restaurant createRestaurantInfo(@RequestBody Restaurant r)
	{
		return restService.createRestaurant(r);
	}
	
	@GetMapping("/getAllRest")
	List<Restaurant> getAllRestaurants()
	{
		return restService.getAllRestaurants();
	}
	
	@PutMapping("/updateRestaurant/{id}")
	Restaurant updateRestaurant(@RequestBody Restaurant r,@PathVariable Integer id)
	{
		return restService.updateRestaurant(r,id);
	}
	
	@GetMapping("/getRestaurantById/{id}")
	Restaurant getRestaurantById(@PathVariable Integer id)
	{
		return restService.getRestaurantById(id);
	}
	
}
