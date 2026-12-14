package tn.unishop.produit;

import jakarta.persistence.*;
import java.math.BigDecimal;

// Table Produit de la base unishop_produits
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
}
