package com.restaurant.menuservice.controller;

import com.restaurant.menuservice.exception.ResourceNotFoundException;
import com.restaurant.menuservice.model.Plat;
import com.restaurant.menuservice.repository.PlatRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Menu", description = "API de gestion des plats")
public class PlatController {

    @Autowired
    PlatRepository rep;

    @GetMapping("/plats")
    @Operation(summary = "Récupérer tous les plats")
    public List<Plat> listePlats() {
        return rep.findAll();
    }

    @GetMapping("/plats/{id}")
    public Plat afficherUnPlat(@PathVariable Long id) {
        return rep.findById(id).orElseThrow(() -> 
            new ResourceNotFoundException("Plat non trouvé avec l'id : " + id));
    }

    @PostMapping("/plats")
    public ResponseEntity<Plat> ajouterPlat(@RequestBody Plat plat) {
        Plat saved = rep.save(plat);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/plats/{id}")
    public Plat updatePlat(@PathVariable Long id, @RequestBody Plat p) {
        Plat plat = rep.findById(id).orElseThrow(() -> 
            new ResourceNotFoundException("Plat non trouvé avec l'id : " + id));
        
        plat.setNom(p.getNom());
        plat.setDescription(p.getDescription());
        plat.setPrix(p.getPrix());
        plat.setCategorie(p.getCategorie());
        plat.setRestaurantId(p.getRestaurantId());
        plat.setDisponible(p.getDisponible());
        
        return rep.save(plat);
    }

    @DeleteMapping("/plats/{id}")
    void deleteById(@PathVariable Long id) {
        rep.deleteById(id);
    }

    @GetMapping("/plats/restaurant/{restaurantId}")
    public List<Plat> platsByRestaurant(@PathVariable Long restaurantId) {
        return rep.findByRestaurantId(restaurantId);
    }

    @GetMapping("/plats/categorie/{categorie}")
    public List<Plat> platsByCategorie(@PathVariable String categorie) {
        return rep.findByCategorie(categorie);
    }

    @GetMapping("/plats/disponibles")
    public List<Plat> platsDisponibles() {
        return rep.findByDisponible(true);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<String> handleNotFound(ResourceNotFoundException exception) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }
}