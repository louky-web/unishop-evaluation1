package tn.unishop.api.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import tn.unishop.api.model.Produit;
import java.util.List;
import java.util.Optional;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
    List<Produit> findByNomContainingOrCategorieContainingOrderByNom(String nom, String categorie);

    // Verrouille le produit : deux commandes ne peuvent pas vendre le meme stock
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select p from Produit p where p.id = :id")
    Optional<Produit> verrouiller(@Param("id") Integer id);
}
