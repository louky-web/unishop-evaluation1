package tn.unishop.api.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.unishop.api.dto.*;
import tn.unishop.api.exception.*;
import tn.unishop.api.model.*;
import tn.unishop.api.repository.*;
import java.math.BigDecimal;

// SERVICE : les regles d'une commande
@Service
public class CommandeService {
    private final ProduitRepository produits;
    private final ClientRepository clients;
    private final CommandeRepository commandes;
    private final LigneCommandeRepository lignes;

    public CommandeService(ProduitRepository produits, ClientRepository clients,
                           CommandeRepository commandes, LigneCommandeRepository lignes) {
        this.produits = produits;
        this.clients = clients;
        this.commandes = commandes;
        this.lignes = lignes;
    }

    // Transaction : tout reussit, ou tout est annule
    @Transactional
    public CommandeReponse commander(CommandeRequete r) {
        // 1. Le produit existe-t-il ?
        Produit p = produits.verrouiller(r.produitId())
                .orElseThrow(() -> new IntrouvableException("Produit introuvable"));
        // 2. Le stock suffit-il ?
        if (p.getStock() < r.quantite()) {
            throw new StockInsuffisantException("Stock insuffisant");
        }
        // 3. Client existant ou nouveau
        Client client = clients.findFirstByEmail(r.email().trim())
                .orElseGet(() -> clients.save(new Client(r.nom().trim(), r.email().trim())));
        // 4. Total, commande et ligne
        BigDecimal total = p.getPrix().multiply(BigDecimal.valueOf(r.quantite()));
        Commande c = commandes.save(new Commande(client, total));
        lignes.save(new LigneCommande(c.getId(), p.getId(), r.quantite(), p.getPrix()));
        // 5. Mise a jour du stock
        p.setStock(p.getStock() - r.quantite());
        return new CommandeReponse(c.getId(), client.getNom(), c.getStatut(), total);
    }
}
