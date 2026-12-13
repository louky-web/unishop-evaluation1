package tn.unishop.api.service;

import org.springframework.stereotype.Service;
import tn.unishop.api.model.Produit;
import tn.unishop.api.repository.ProduitRepository;
import java.util.List;
import java.util.Optional;

// SERVICE : la logique metier des produits
@Service
public class ProduitService {
    private final ProduitRepository repository;

    // Injection de dependances : Spring fournit le repository (pas de "new")
    public ProduitService(ProduitRepository repository) {
        this.repository = repository;
    }

    // Sans mot cle : tous les produits, sinon une recherche
    public List<Produit> lister(String q) {
        String mot = (q == null) ? "" : q.trim();
        return repository.findByNomContainingOrCategorieContainingOrderByNom(mot, mot);
    }

    public Optional<Produit> trouver(int id) {
        return repository.findById(id);
    }
}
