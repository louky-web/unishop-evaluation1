package tn.unishop.commande;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Microservice des commandes : il demarre seul, sur son propre port
@SpringBootApplication
public class CommandeApplication {
    public static void main(String[] args) {
        SpringApplication.run(CommandeApplication.class, args);
    }
}
