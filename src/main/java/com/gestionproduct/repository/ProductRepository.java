package com.gestionproduct.repository;

import com.gestionproduct.entities.product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<product, Long> {
    List<product> findByNameContaining(String keyword);
}
