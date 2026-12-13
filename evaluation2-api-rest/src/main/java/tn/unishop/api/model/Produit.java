package tn.unishop.api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

// MODELE : une ligne de la table Produit
@Entity
@Table(name = "Produit")
public class Produit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private String description;
    private BigDecimal prix;
    private String categorie;
    private int stock;

    // Les getters servent a produire le JSON
    public Integer getId() { return id; }
    public String getNom() { return nom; }
    public String getDescription() { return description; }
    public BigDecimal getPrix() { return prix; }
    public String getCategorie() { return categorie; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
}
