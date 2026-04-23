package com.mazThinker.tpSar.service;

import com.mazThinker.tpSar.model.Produit;
import com.mazThinker.tpSar.repo.produitRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProduitService {
    @Autowired
    private produitRepo repo;
    public ResponseEntity<List<Produit>> getAllProduct() {
        List<Produit> products = new ArrayList<>();
        products=repo.findAll();
        return new ResponseEntity<>(products,HttpStatus.OK);
    }


    public ResponseEntity<Produit> getProduitById(Long id) {
        Produit produit = repo.findById(id).orElse(null);
        if (produit != null) {
            return new ResponseEntity<>(produit, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<Produit> createProduit(Produit produit) {
        Produit produit1 =repo.save(produit);
        return new ResponseEntity<>(produit1,HttpStatus.CREATED);
    }

    public ResponseEntity<Produit> updateProduit(Long id, Produit produit) {
        Produit produit1 = repo.findById(id).orElse(null);
        if (produit1 != null) {
            produit.setId(id);  // ✅ Force l'ID → JPA fait UPDATE
            return new ResponseEntity<>(repo.save(produit), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    public ResponseEntity<Void> deleteProduit(Long id) {
        Produit produit1=repo.findById(id).orElse(null);
        if (produit1 != null) {
            repo.delete(produit1);
            return new ResponseEntity<>( HttpStatus.NO_CONTENT);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }



    }



    public ResponseEntity<List<Produit>> getProduitByStock(Integer stock) {
        List<Produit> produits = repo.findByStock(stock);
        if (produits != null && !produits.isEmpty()) {
            return new ResponseEntity<>(produits, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }


    public ResponseEntity<List<Produit>> getProduitByPrixGte(double prix) {
        List<Produit> produits = repo.findByPrixGreaterThanEqual(prix);
        return produits.isEmpty()
                ? new ResponseEntity<>(HttpStatus.NOT_FOUND)
                : new ResponseEntity<>(produits, HttpStatus.OK);
    }

    public ResponseEntity<List<Produit>> searchProduit(String q) {
        List<Produit> produits = repo.findByNomContaining(q);
        return produits.isEmpty()
                ? new ResponseEntity<>(HttpStatus.NOT_FOUND)
                : new ResponseEntity<>(produits, HttpStatus.OK);
    }


}
