package sn.edu.ugb.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.ugb.demo.entities.Produit;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit,Long> {
    // Vérifier si un nom existe déjà (pour éviter les doublons)
    boolean existsByNom(String nom);

    // Recherche de produits par nom (insensible à la casse)
    List<Produit> findByNomContainingIgnoreCase(String nom);

}
