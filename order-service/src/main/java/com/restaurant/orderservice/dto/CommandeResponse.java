package com.restaurant.orderservice.dto;

import java.time.LocalDateTime;

public class CommandeResponse {
    private Long id;
    private RestaurantDto restaurant;
    private PlatDto plat;
    private Integer quantite;
    private String statut;
    private String nomClient;
    private String adresseLivraison;
    private LocalDateTime dateCommande;
    private Double prixTotal;

    public CommandeResponse() {}

    public CommandeResponse(Long id, RestaurantDto restaurant, PlatDto plat, Integer quantite, 
                           String statut, String nomClient, String adresseLivraison,
                           LocalDateTime dateCommande, Double prixTotal) {
        this.id = id;
        this.restaurant = restaurant;
        this.plat = plat;
        this.quantite = quantite;
        this.statut = statut;
        this.nomClient = nomClient;
        this.adresseLivraison = adresseLivraison;
        this.dateCommande = dateCommande;
        this.prixTotal = prixTotal;
    }

    // GETTERS ET SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public RestaurantDto getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(RestaurantDto restaurant) {
        this.restaurant = restaurant;
    }

    public PlatDto getPlat() {
        return plat;
    }

    public void setPlat(PlatDto plat) {
        this.plat = plat;
    }

    public Integer getQuantite() {
        return quantite;
    }

    public void setQuantite(Integer quantite) {
        this.quantite = quantite;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    public String getAdresseLivraison() {
        return adresseLivraison;
    }

    public void setAdresseLivraison(String adresseLivraison) {
        this.adresseLivraison = adresseLivraison;
    }

    public LocalDateTime getDateCommande() {
        return dateCommande;
    }

    public void setDateCommande(LocalDateTime dateCommande) {
        this.dateCommande = dateCommande;
    }

    public Double getPrixTotal() {
        return prixTotal;
    }

    public void setPrixTotal(Double prixTotal) {
        this.prixTotal = prixTotal;
    }
}