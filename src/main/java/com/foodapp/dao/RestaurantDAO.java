package com.foodapp.dao;

import java.util.List;

import com.foodapp.model.Restaurant;

public interface RestaurantDAO
{
	

	    void addRestaurant(Restaurant restaurant);

	    Restaurant getRestaurantById(int id);

	    List<Restaurant> getAllRestaurants();

	    void updateRestaurant(Restaurant restaurant);

	    void deleteRestaurant(int id);
	}



