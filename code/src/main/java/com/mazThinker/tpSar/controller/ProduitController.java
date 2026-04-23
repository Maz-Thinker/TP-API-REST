package com.mazThinker.tpSar.controller;

import com.mazThinker.tpSar.model.Produit;
import com.mazThinker.tpSar.service.ProduitService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/produits")
public class ProduitController {

    @Autowired
    private ProduitService produitService;

    // GET /produits?stock=12
    @GetMapping("")
    public ResponseEntity<List<Produit>> getProduitByStock(@RequestParam(required = false) Integer stock,
                                                           @RequestParam(required = false) Double prix_gte,
                                                           @RequestParam(required = false) String q) {
        if (stock != null) {
            return produitService.getProduitByStock(stock);
        } else if (prix_gte != null) {
            return produitService.getProduitByPrixGte(prix_gte);
        } else if (q != null) {
            return produitService.searchProduit(q);
        } else {
            return produitService.getAllProduct();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<Produit> getProduitById(@PathVariable Long id) {
        return produitService.getProduitById(id);
    }

    @PostMapping("")
    public ResponseEntity<Produit> createProduit(@RequestBody Produit produit) {
        return produitService.createProduit(produit);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Produit> updateProduit(@PathVariable Long id, @RequestBody Produit produit) {
        return produitService.updateProduit(id, produit);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduit(@PathVariable Long id) {
        return produitService.deleteProduit(id);
    }


}
