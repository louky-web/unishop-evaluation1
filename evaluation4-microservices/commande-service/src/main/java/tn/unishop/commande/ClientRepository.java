package tn.unishop.commande;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Integer> {
    // Permet de reutiliser un client existant (evite les doublons)
    Optional<Client> findFirstByEmail(String email);
}
