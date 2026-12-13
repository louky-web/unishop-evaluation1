package tn.unishop.api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

// Table LigneCommande : quel produit, quelle quantite
@Entity
@Table(name = "LigneCommande")
@IdClass(LigneCommandeId.class)
public class LigneCommande {
    @Id
    @Column(name = "commande_id")
    private Integer commandeId;
    @Id
    @Column(name = "produit_id")
    private Integer produitId;
    private int quantite;
    @Column(name = "prix_unitaire")
    private BigDecimal prixUnitaire;

    protected LigneCommande() { }
    public LigneCommande(Integer commandeId, Integer produitId, int quantite, BigDecimal prixUnitaire) {
        this.commandeId = commandeId;
        this.produitId = produitId;
        this.quantite = quantite;
        this.prixUnitaire = prixUnitaire;
    }
}
