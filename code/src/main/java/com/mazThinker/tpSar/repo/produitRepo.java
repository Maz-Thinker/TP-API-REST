package com.mazThinker.tpSar.repo;

import com.mazThinker.tpSar.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface produitRepo extends JpaRepository<Produit,Long> {

    Produit findByNom(String nom);
    List<Produit> findByPrix(double prix);
    List<Produit> findByStock(Integer stock);
    List<Produit> findByPrixGreaterThanEqual(double prix);     // ✅ prix_gte
    List<Produit> findByNomContaining(String q);               // ✅ q=recherche

}
