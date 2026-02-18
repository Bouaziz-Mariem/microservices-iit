package com.restaurant.orderservice.repository;

import com.restaurant.orderservice.model.Commande;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CommandeRepository extends JpaRepository<Commande, Long> {
    List<Commande> findByRestaurantId(Long restaurantId);
    List<Commande> findByStatut(String statut);
    List<Commande> findByNomClient(String nomClient);
}