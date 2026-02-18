package com.restaurant.orderservice.controller;

import com.restaurant.orderservice.client.PlatClient;
import com.restaurant.orderservice.client.RestaurantClient;
import com.restaurant.orderservice.dto.CommandeResponse;
import com.restaurant.orderservice.dto.PlatDto;
import com.restaurant.orderservice.dto.RestaurantDto;
import com.restaurant.orderservice.exception.ResourceNotFoundException;
import com.restaurant.orderservice.model.Commande;
import com.restaurant.orderservice.repository.CommandeRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Commande", description = "API de gestion des commandes")
public class CommandeController {

    @Autowired
    CommandeRepository rep;

    @Autowired
    RestaurantClient restaurantClient;

    @Autowired
    PlatClient platClient;

    @GetMapping("/commandes")
    @Operation(summary = "Récupérer toutes les commandes")
    public List<Commande> listeCommandes() {
        return rep.findAll();
    }

    @GetMapping("/commandes/{id}")
    public CommandeResponse afficherUneCommande(@PathVariable Long id) {
        Commande commande = rep.findById(id).orElseThrow(() -> 
            new ResourceNotFoundException("Commande non trouvée avec l'id : " + id));

        RestaurantDto restaurant = restaurantClient.afficherById(commande.getRestaurantId());
        PlatDto plat = platClient.afficherById(commande.getPlatId());

        return new CommandeResponse(
            commande.getId(),
            restaurant,
            plat,
            commande.getQuantite(),
            commande.getStatut(),
            commande.getNomClient(),
            commande.getAdresseLivraison(),
            commande.getDateCommande(),
            commande.getPrixTotal()
        );
    }

    @PostMapping("/commandes")
    public ResponseEntity<Commande> ajouterCommande(@RequestBody Commande commande) {
        RestaurantDto restaurant = restaurantClient.afficherById(commande.getRestaurantId());
        if (restaurant == null || !restaurant.getOuvert()) {
            throw new RuntimeException("Restaurant fermé ou inexistant");
        }

        PlatDto plat = platClient.afficherById(commande.getPlatId());
        if (plat == null || !plat.getDisponible()) {
            throw new RuntimeException("Plat indisponible");
        }

        Double prixTotal = plat.getPrix() * commande.getQuantite();
        commande.setPrixTotal(prixTotal);

        Commande saved = rep.save(commande);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping("/commandes/{id}")
    public Commande updateCommande(@PathVariable Long id, @RequestBody Commande c) {
        Commande commande = rep.findById(id).orElseThrow(() -> 
            new ResourceNotFoundException("Commande non trouvée avec l'id : " + id));
        
        commande.setStatut(c.getStatut());
        commande.setQuantite(c.getQuantite());
        commande.setNomClient(c.getNomClient());
        commande.setAdresseLivraison(c.getAdresseLivraison());
        
        return rep.save(commande);
    }

    @DeleteMapping("/commandes/{id}")
    void deleteById(@PathVariable Long id) {
        rep.deleteById(id);
    }

    @GetMapping("/commandes/restaurant/{restaurantId}")
    public List<Commande> commandesByRestaurant(@PathVariable Long restaurantId) {
        return rep.findByRestaurantId(restaurantId);
    }

    @GetMapping("/commandes/statut/{statut}")
    public List<Commande> commandesByStatut(@PathVariable String statut) {
        return rep.findByStatut(statut);
    }

    @GetMapping("/commandes/client/{nomClient}")
    public List<Commande> commandesByClient(@PathVariable String nomClient) {
        return rep.findByNomClient(nomClient);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ResponseEntity<String> handleNotFound(ResourceNotFoundException exception) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(exception.getMessage());
    }
}