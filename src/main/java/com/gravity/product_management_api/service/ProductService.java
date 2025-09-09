package com.gravity.product_management_api.service;

import com.gravity.product_management_api.model.Product;
import com.gravity.product_management_api.repository.ProductRepository;
import com.gravity.product_management_api.exception.ProductNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository repository;

    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    // Get all products
    public List<Product> getAllProducts(){
        return repository.findAll();
    }

    // Get paginated + sorted products
    public Page<Product> getProducts(Pageable pageable){
        return repository.findAll(pageable);
    }

    // Save product
    public Product saveProduct(Product product){
        return repository.save(product);
    }

    // Get single product or throw exception
    public Product getProductById(Long id){
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // Update product or throw exception
    public Product updateProduct(Long id, Product updatedProduct){
        return repository.findById(id)
                .map(product -> {
                    product.setName(updatedProduct.getName());
                    product.setPrice(updatedProduct.getPrice());
                    return repository.save(product);
                })
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // Delete product or throw exception
    public void deleteProduct(Long id){
        if(repository.existsById(id)){
            repository.deleteById(id);
        } else {
            throw new ProductNotFoundException(id);
        }
    }
}
