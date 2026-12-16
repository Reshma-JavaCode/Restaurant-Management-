package com.vcube.restaurantmanagementservices.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="fooditems72")
@Setter
@Getter
public class FoodItems {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	Integer id;
	
	String name;
	Double price;
	
	@JoinColumn(name="restaurant_id",referencedColumnName="id")
	@ManyToOne //Many food items belong to one restaurant.
	Restaurant restaurant;

}
