package tn.unishop.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.unishop.api.model.Commande;

public interface CommandeRepository extends JpaRepository<Commande, Integer> { }
