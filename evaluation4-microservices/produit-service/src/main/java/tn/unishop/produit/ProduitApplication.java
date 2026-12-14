package tn.unishop.produit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Microservice des produits : il demarre seul, sur son propre port
@SpringBootApplication
public class ProduitApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProduitApplication.class, args);
    }
}
