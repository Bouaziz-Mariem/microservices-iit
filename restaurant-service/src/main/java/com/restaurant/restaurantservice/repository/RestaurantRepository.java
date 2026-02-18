package com.restaurant.restaurantservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.restaurant.restaurantservice.model.Restaurant;

@Repository
public interface RestaurantRepository extends JpaRepository<Restaurant,Long>{
	List<Restaurant> findByTypeCuisine(String typeCuisine);
    List<Restaurant> findByOuvert(Boolean ouvert);
}
