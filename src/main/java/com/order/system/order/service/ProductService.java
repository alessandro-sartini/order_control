package com.order.system.order.service;

import java.util.List;

import com.order.system.order.dto.ProductDto;

public interface ProductService {
    
    ProductDto createProduct(ProductDto productDto);

    List<ProductDto> getAllProducts();

    ProductDto getProductById(Long id);

    ProductDto updateProduct(Long id, ProductDto productDto);

    void deleteProduct(Long id);
}
