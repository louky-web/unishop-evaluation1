package tn.unishop.api.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

// Table Commande
@Entity
@Table(name = "Commande")
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    // Plusieurs commandes peuvent appartenir au meme client
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Client client;
    private String statut = "EN_ATTENTE";
    @Column(name = "montant_total")
    private BigDecimal montantTotal;

    protected Commande() { }
    public Commande(Client client, BigDecimal montantTotal) { this.client = client; this.montantTotal = montantTotal; }
    public Integer getId() { return id; }
    public Client getClient() { return client; }
    public String getStatut() { return statut; }
    public BigDecimal getMontantTotal() { return montantTotal; }
}
