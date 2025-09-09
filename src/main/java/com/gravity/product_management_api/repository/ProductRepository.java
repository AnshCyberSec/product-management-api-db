package com.gravity.product_management_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.gravity.product_management_api.model.Product;


public interface ProductRepository extends JpaRepository<Product, Long> {

}
