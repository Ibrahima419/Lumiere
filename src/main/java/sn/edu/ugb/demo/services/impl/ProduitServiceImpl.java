package sn.edu.ugb.demo.services.impl;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;
import sn.edu.ugb.demo.entities.Produit;
import sn.edu.ugb.demo.repositories.ProduitRepository;
import sn.edu.ugb.demo.services.ProduitService;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProduitServiceImpl implements ProduitService {


    private ProduitRepository produitRepository;

    public ProduitServiceImpl(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }

    @Override
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }

    @Override
    public Optional<Produit> getProduitById(Long id) {
        return produitRepository.findById(id);
    }

    @Override
    public Produit createProduit(Produit produit) {
        // Vérifier si un produit avec le même nom existe déjà
        if (produitRepository.existsByNom(produit.getNom())) {
            throw new RuntimeException("Un produit avec ce nom existe déjà");
        }
        return produitRepository.save(produit);
    }

    @Override
    public Produit updateProduit(Long id, Produit produitDetails) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id: " + id));

        // Vérifier l'unicité du nom si modifié
        if (!produit.getNom().equals(produitDetails.getNom()) &&
                produitRepository.existsByNom(produitDetails.getNom())) {
            throw new RuntimeException("Un produit avec ce nom existe déjà");
        }

        produit.setNom(produitDetails.getNom());
        produit.setPrix(produitDetails.getPrix());
        produit.setQuantite(produitDetails.getQuantite());
        produit.setDescription(produitDetails.getDescription());

        return produitRepository.save(produit);
    }

    @Override
    public void deleteProduit(Long id) {
        Produit produit = produitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produit non trouvé avec l'id: " + id));
        produitRepository.delete(produit);
    }

    @Override
    public boolean existsByNom(String nom) {
        return produitRepository.existsByNom(nom);
    }

    @Override
    public List<Produit> rechercherParNom(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return produitRepository.findAll();
        }
        return produitRepository.findByNomContainingIgnoreCase(keyword);
    }
}



