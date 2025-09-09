package com.gravity.product_management_api.controller;

import com.gravity.product_management_api.dto.ProductDTO;
import com.gravity.product_management_api.exception.ProductNotFoundException;
import com.gravity.product_management_api.mapper.ProductMapper;
import com.gravity.product_management_api.model.Product;
import com.gravity.product_management_api.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService service;
    private final ProductMapper mapper;

    public ProductController(ProductService service, ProductMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    // Create product
    @PostMapping
    public ResponseEntity<ProductDTO> addProduct(@Valid @RequestBody Product product) {
        Product saved = service.saveProduct(product);
        return ResponseEntity.ok(mapper.toDTO(saved));
    }

    // Get all products
    @GetMapping
    public List<ProductDTO> getAllProducts() {
        return service.getAllProducts()
                .stream()
                .map(mapper::toDTO)
                .collect(Collectors.toList());
    }

    // Get paginated + sorted products
    @GetMapping("/paginated")
    public Page<ProductDTO> getPaginatedProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String order
    ) {
        Sort sort = order.equalsIgnoreCase("desc") ?
                Sort.by(sortBy).descending() :
                Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, size, sort);
        return service.getProducts(pageable)
                .map(mapper::toDTO);
    }

    // Get single product by id

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        Product product = service.getProductById(id);
        return ResponseEntity.ok(mapper.toDTO(product));
    }

    // Update product
    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long id,
                                                    @Valid @RequestBody Product product) {
        Product updated = service.updateProduct(id, product);
        return ResponseEntity.ok(mapper.toDTO(updated));
    }

    // Delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        service.deleteProduct(id);
        return ResponseEntity.ok("Product deleted successfully!");
    }
}
