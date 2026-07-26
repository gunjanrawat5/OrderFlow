package com.gunjan.orderflow.mapper;

import com.gunjan.orderflow.dto.CreateProductRequestDTO;
import com.gunjan.orderflow.dto.ProductResponseDTO;
import com.gunjan.orderflow.entity.Product;

public class ProductEntityDTOMapper {
    public static ProductResponseDTO convertProductToProductResponseDTO(Product product){
        ProductResponseDTO productResponseDTO = new ProductResponseDTO();
        productResponseDTO.setDescription(product.getDescription());
        productResponseDTO.setPrice(product.getPrice());
        productResponseDTO.setName(product.getName());
        productResponseDTO.setDescription(product.getDescription());
        productResponseDTO.setImageURL(product.getImageURL());
        productResponseDTO.setCategory(product.getCategory().getName());
        return productResponseDTO;
    }

    public static Product convertCreateProductRequestDTOToProduct(CreateProductRequestDTO createProductRequestDTO){
        Product product = new Product();
        product.setName(createProductRequestDTO.getName());
        product.setDescription(createProductRequestDTO.getDescription());
        product.setPrice(createProductRequestDTO.getPrice());
        product.setRating(0);
        product.setImageURL(createProductRequestDTO.getImageURL());
        return product;
    }
}
