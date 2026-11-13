package com.vcube.restaurantmanagementservices.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	// Food item and restaurant not found
	@ExceptionHandler({FoodItemNotFoundException.class, RestaurantNotFoundException.class})
	public ResponseEntity<String> handleNotFoundExceptions(RuntimeException ex)
	{
		return new ResponseEntity<String>(ex.getMessage(),HttpStatus.NOT_FOUND);//404
	}
	
	 // Invalid input
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<String> handleInvalidInput(IllegalArgumentException ex)
	{
		return new ResponseEntity<String>(ex.getMessage(),HttpStatus.BAD_REQUEST);//400
	}
	
	//General Exceptions
	@ExceptionHandler(Exception.class)
	public ResponseEntity<String> GeneralExceptions(Exception ex)
	{
		return new ResponseEntity<String>("Something Went Wrong !!!",HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
