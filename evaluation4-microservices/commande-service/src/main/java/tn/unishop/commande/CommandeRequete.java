package tn.unishop.commande;

import jakarta.validation.constraints.*;

// DTO recu : les donnees sont verifiees automatiquement
public record CommandeRequete(
        @NotBlank @Size(max = 120) String nom,
        @NotBlank @Email @Size(max = 180) String email,
        @NotNull Integer produitId,
        @NotNull @Min(1) Integer quantite) { }
