package com.gravity.product_management_api.mapper;

import com.gravity.product_management_api.model.Product;
import com.gravity.product_management_api.dto.ProductDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductDTO toDTO(Product product);
    Product toEntity(ProductDTO dto);
}

