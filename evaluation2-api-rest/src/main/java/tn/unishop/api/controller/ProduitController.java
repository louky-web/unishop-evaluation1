package tn.unishop.api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.unishop.api.model.Produit;
import tn.unishop.api.service.ProduitService;
import java.util.List;

// CONTROLEUR REST : recoit les requetes HTTP et repond en JSON
@RestController
@RequestMapping("/api/produits")
public class ProduitController {
    private final ProduitService service;

    public ProduitController(ProduitService service) {
        this.service = service;
    }

    // GET /api/produits  ou  GET /api/produits?q=Audio
    @GetMapping
    public List<Produit> lister(@RequestParam(required = false) String q) {
        return service.lister(q);
    }

    // GET /api/produits/1  (200 si trouve, 404 sinon)
    @GetMapping("/{id}")
    public ResponseEntity<Produit> trouver(@PathVariable int id) {
        return ResponseEntity.of(service.trouver(id));
    }
}
