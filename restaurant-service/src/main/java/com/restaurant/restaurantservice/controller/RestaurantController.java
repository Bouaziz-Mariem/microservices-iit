package com.restaurant.restaurantservice.controller;

import com.restaurant.restaurantservice.exception.ResourceNotFoundException;
import com.restaurant.restaurantservice.model.Restaurant;
import com.restaurant.restaurantservice.repository.RestaurantRepository;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Restaurant", description = "API de gestion des restaurants")
public class RestaurantController {

    @Autowired
    RestaurantRepository rep;

    @GetMapping("/restaurants")
    @Operation(summary = "Récupérer tous les restaurants")
    public List<Restaurant> listeRestaurants() {
        return rep.findAll();
    }

    @GetMapping("/restaurants/{id}")
    public Restaurant afficherUnRestaurant(@PathVariable Long id) {
        return rep.findById(id).orElseThrow(() -> 
            new ResourceNotFoundException("Restaurant non trouvé avec l'id : " + id));
    }

    @PostMapping("/restaurants")
    public ResponseEntity<Restaurant> ajouterRestaurant(@RequestBody Restaurant restaurant) {
        Restaurant saved = rep.save(restaurant);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/restaurants/{id}")
    public Restaurant updateRestaurant(@PathVariable Long id, @RequestBody Restaurant r) {
        Restaurant restaurant = rep.findById(id).orElseThrow(() -> 
            new ResourceNotFoundException("Restaurant non trouvé avec l'id : " + id));
        
        restaurant.setNom(r.getNom());
        restaurant.setAdresse(r.getAdresse());
        restaurant.setTelephone(r.getTelephone());
        restaurant.setTypeCuisine(r.getTypeCuisine());
        restaurant.setCapacite(r.getCapacite());
        restaurant.setOuvert(r.getOuvert());
        
        return rep.save(restaurant);
    }

    @DeleteMapping("/restaurants/{id}")
    void deleteById(@PathVariable Long id) {
        rep.deleteById(id);
    }

    @GetMapping("/restaurants/type/{typeCuisine}")
    public List<Restaurant> restaurantsByType(@PathVariable String typeCuisine) {
        return rep.findByTypeCuisine(typeCuisine);
    }

    @GetMapping("/restaurants/ouverts")
    public List<Restaurant> restaurantsOuverts() {
        return rep.findByOuvert(true);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<String> handleNotFound(ResourceNotFoundException exception) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }
}