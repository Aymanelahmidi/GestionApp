package com.gestionproduct.controllers;

import com.gestionproduct.entities.product;
import com.gestionproduct.repository.ProductRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductRestController {

    private final ProductRepository productRepository;

    public ProductRestController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // GET /products
    @GetMapping
    public List<product> getAllProducts() {
        return productRepository.findAll();
    }

    // GET /products/{id}
    @GetMapping("/{id}")
    public product getProductById(@PathVariable Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit non trouvé"));
    }

    // GET /products/search?keyword=xxx
    @GetMapping("/search")
    public List<product> searchProducts(@RequestParam String keyword) {
        return productRepository.findByNameContaining(keyword);
    }

    // POST /products
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public product createProduct(@RequestBody product p) {
        return productRepository.save(p);
    }

    // PUT /products/{id}
    @PutMapping("/{id}")
    public product updateProduct(@PathVariable Long id, @RequestBody product p) {
        if (!productRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit non trouvé");
        }
        p.setId(id);
        return productRepository.save(p);
    }

    // DELETE /products/{id}
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(@PathVariable Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit non trouvé");
        }
        productRepository.deleteById(id);
    }
}
