package com.gunjan.orderflow.service;

import com.gunjan.orderflow.dto.CreateProductRequestDTO;
import com.gunjan.orderflow.dto.ProductResponseDTO;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    ProductResponseDTO getProductById(UUID productId);
    List<ProductResponseDTO> getAllProducts();
    ProductResponseDTO createProduct(CreateProductRequestDTO createProductRequestDTO);
    ProductResponseDTO updateProduct(UUID productId, CreateProductRequestDTO createProductRequestDTO);
    boolean deleteProduct(UUID productId);
}
