package com.vcube.restaurantmanagementservices.exception;

public class RestaurantNotFoundException extends RuntimeException{

	public RestaurantNotFoundException(String msg)
	{
		super(msg);
	}
}
