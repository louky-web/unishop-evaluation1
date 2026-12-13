package tn.unishop.api.model;

import jakarta.persistence.*;

// Table Client
@Entity
@Table(name = "Client")
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nom;
    private String email;

    protected Client() { }
    public Client(String nom, String email) { this.nom = nom; this.email = email; }
    public String getNom() { return nom; }
}
