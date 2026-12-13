package tn.unishop.api.model;

import java.io.Serializable;
import java.util.Objects;

// Cle composee de LigneCommande (commande + produit)
public class LigneCommandeId implements Serializable {
    private Integer commandeId;
    private Integer produitId;

    @Override
    public boolean equals(Object o) {
        return o instanceof LigneCommandeId autre
                && Objects.equals(commandeId, autre.commandeId)
                && Objects.equals(produitId, autre.produitId);
    }

    @Override
    public int hashCode() { return Objects.hash(commandeId, produitId); }
}
