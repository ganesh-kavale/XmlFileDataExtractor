package com.application.xmldataextractor.repository;

import com.application.xmldataextractor.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
