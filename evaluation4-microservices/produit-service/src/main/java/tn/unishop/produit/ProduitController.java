package tn.unishop.produit;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

// API REST du service produit
@RestController
@RequestMapping("/api/produits")
public class ProduitController {
    private final ProduitRepository produits;

    public ProduitController(ProduitRepository produits) {
        this.produits = produits;
    }

    // GET /api/produits  ou  GET /api/produits?q=Audio
    @GetMapping
    public List<Produit> lister(@RequestParam(required = false) String q) {
        String mot = (q == null) ? "" : q.trim();
        return produits.findByNomContainingOrCategorieContainingOrderByNom(mot, mot);
    }

    // GET /api/produits/1  (200 ou 404)
    @GetMapping("/{id}")
    public ResponseEntity<Produit> trouver(@PathVariable int id) {
        return ResponseEntity.of(produits.findById(id));
    }

    // POST /api/produits/1/reserver?quantite=2  (appele par commande-service)
    @PostMapping("/{id}/reserver")
    @Transactional
    public void reserver(@PathVariable int id, @RequestParam int quantite) {
        verifier(id, quantite);
        if (produits.reserver(id, quantite) == 0) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock insuffisant");
        }
    }

    // POST /api/produits/1/liberer?quantite=2  (annulation)
    @PostMapping("/{id}/liberer")
    @Transactional
    public void liberer(@PathVariable int id, @RequestParam int quantite) {
        verifier(id, quantite);
        produits.liberer(id, quantite);
    }

    private void verifier(int id, int quantite) {
        if (quantite <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantite invalide");
        }
        if (!produits.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable");
        }
    }
}
