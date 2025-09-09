package com.gravity.product_management_api.service;

import com.gravity.product_management_api.model.Product;
import com.gravity.product_management_api.repository.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    public Page<Product> getProducts(Pageable pageable){
        return repository.findAll(pageable);
    }

    public Product saveProduct(Product product){
        return repository.save(product);
    }

    public List<Product> getAllProducts(){
        return repository.findAll();
    }

    public Optional<Product> getProductById(Long id){
        return repository.findById(id);
    }

    public Product updateProduct(Long id, Product updateProduct){
        return repository.findById(id)
                .map(product -> {
                    product.setName(updateProduct.getName());
                    product.setPrice(updateProduct.getPrice());
                    return repository.save(product);
                }).orElse(null);
    }

    public boolean deleteProduct(Long id){
        if(repository.existsById(id)){
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
