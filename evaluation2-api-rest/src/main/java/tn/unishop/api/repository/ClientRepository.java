package tn.unishop.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.unishop.api.model.Client;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Integer> {
    // Permet de reutiliser un client existant (evite les doublons)
    Optional<Client> findFirstByEmail(String email);
}
