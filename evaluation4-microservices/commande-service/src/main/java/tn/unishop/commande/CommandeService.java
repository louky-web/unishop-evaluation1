package tn.unishop.commande;

import org.springframework.stereotype.Service;
import org.springframework.transaction.support.TransactionTemplate;
import java.math.BigDecimal;

// Les regles d'une commande
@Service
public class CommandeService {
    private final ProduitClient produits;
    private final ClientRepository clients;
    private final CommandeRepository commandes;
    private final LigneCommandeRepository lignes;
    private final TransactionTemplate transaction;

    public CommandeService(ProduitClient produits, ClientRepository clients,
                           CommandeRepository commandes, LigneCommandeRepository lignes,
                           TransactionTemplate transaction) {
        this.produits = produits;
        this.clients = clients;
        this.commandes = commandes;
        this.lignes = lignes;
        this.transaction = transaction;
    }

    public CommandeReponse commander(CommandeRequete r) {
        // 1. Demander le produit et son prix au service produit
        ProduitClient.Produit p = produits.trouver(r.produitId());
        // 2. Reserver le stock (refus 409 s'il n'y en a pas assez)
        produits.reserver(p.id(), r.quantite());
        try {
            // 3. Enregistrer la commande dans NOTRE base (transaction locale)
            return transaction.execute(etat -> {
                Client client = clients.findFirstByEmail(r.email().trim())
                        .orElseGet(() -> clients.save(new Client(r.nom().trim(), r.email().trim())));
                BigDecimal total = p.prix().multiply(BigDecimal.valueOf(r.quantite()));
                Commande c = commandes.save(new Commande(client, total));
                lignes.save(new LigneCommande(c.getId(), p.id(), r.quantite(), p.prix()));
                return new CommandeReponse(c.getId(), client.getNom(), c.getStatut(), total);
            });
        } catch (RuntimeException e) {
            // 4. Compensation : l'enregistrement a echoue, on rend le stock
            produits.liberer(p.id(), r.quantite());
            throw e;
        }
    }
}
