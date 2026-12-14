package tn.unishop.commande;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;
import java.math.BigDecimal;
import java.util.function.Supplier;

// Communication avec produit-service par REST.
// commande-service n'accede JAMAIS a la base des produits.
@Component
public class ProduitClient {

    // Les informations du produit dont la commande a besoin
    public record Produit(int id, String nom, BigDecimal prix, int stock) { }

    private final RestClient api;

    public ProduitClient(@Value("${produit.url}") String url) {
        this.api = RestClient.create(url);
    }

    public Produit trouver(int id) {
        return appeler(() -> api.get().uri("/api/produits/{id}", id).retrieve().body(Produit.class));
    }

    public void reserver(int id, int quantite) {
        appeler(() -> api.post().uri("/api/produits/{id}/reserver?quantite={q}", id, quantite)
                .retrieve().toBodilessEntity());
    }

    public void liberer(int id, int quantite) {
        appeler(() -> api.post().uri("/api/produits/{id}/liberer?quantite={q}", id, quantite)
                .retrieve().toBodilessEntity());
    }

    // Traduit les erreurs de l'autre service en reponses claires
    private <T> T appeler(Supplier<T> appel) {
        try {
            return appel.get();
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable");
        } catch (HttpClientErrorException.Conflict e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock insuffisant");
        } catch (ResourceAccessException e) {
            // Le service produit est arrete
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE, "Service produit indisponible");
        }
    }
}
