package tn.unishop.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.unishop.api.model.LigneCommande;
import tn.unishop.api.model.LigneCommandeId;

public interface LigneCommandeRepository extends JpaRepository<LigneCommande, LigneCommandeId> { }
