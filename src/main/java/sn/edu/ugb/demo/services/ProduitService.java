package sn.edu.ugb.demo.services;

import sn.edu.ugb.demo.entities.Produit;

import java.util.List;
import java.util.Optional;

public interface ProduitService {
    List<Produit> getAllProduits();
    Optional<Produit> getProduitById(Long id);
    Produit createProduit(Produit produit);
    Produit updateProduit(Long id, Produit produitDetails);
    void deleteProduit(Long id);
    boolean existsByNom(String nom);

    List<Produit> rechercherParNom(String keyword);
}
