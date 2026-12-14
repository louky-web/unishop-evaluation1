package tn.unishop.produit;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

// Acces a la base des produits
public interface ProduitRepository extends JpaRepository<Produit, Integer> {

    // Recherche par nom ou categorie (fonction Recherche de UniShop)
    java.util.List<Produit> findByNomContainingOrCategorieContainingOrderByNom(String nom, String categorie);

    // Retire du stock en une seule requete, seulement s'il en reste assez.
    // Renvoie 1 si reussi, 0 sinon.
    @Modifying
    @Query("update Produit p set p.stock = p.stock - :q where p.id = :id and p.stock >= :q")
    int reserver(@Param("id") int id, @Param("q") int quantite);

    // Remet le stock (si la commande echoue ensuite)
    @Modifying
    @Query("update Produit p set p.stock = p.stock + :q where p.id = :id")
    int liberer(@Param("id") int id, @Param("q") int quantite);
}
