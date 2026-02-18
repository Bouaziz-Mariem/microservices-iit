package com.restaurant.menuservice.repository;

import com.restaurant.menuservice.model.Plat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PlatRepository extends JpaRepository<Plat, Long> {
    List<Plat> findByRestaurantId(Long restaurantId);
    List<Plat> findByCategorie(String categorie);
    List<Plat> findByDisponible(Boolean disponible);
}