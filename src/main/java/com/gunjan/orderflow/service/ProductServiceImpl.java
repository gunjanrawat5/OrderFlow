package com.gunjan.orderflow.service;

import com.gunjan.orderflow.dto.CreateProductRequestDTO;
import com.gunjan.orderflow.dto.ProductResponseDTO;
import com.gunjan.orderflow.entity.Category;
import com.gunjan.orderflow.entity.Product;
import com.gunjan.orderflow.exception.CategoryNotFoundException;
import com.gunjan.orderflow.exception.ProductNotFoundException;
import com.gunjan.orderflow.mapper.ProductEntityDTOMapper;
import com.gunjan.orderflow.repository.CategoryRepository;
import com.gunjan.orderflow.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public ProductResponseDTO getProductById(UUID productId) {
        Product product = productRepository.findById(productId).orElseThrow(
                ()-> new ProductNotFoundException("Product with given id not found")
        );
        return ProductEntityDTOMapper.convertProductToProductResponseDTO(product);
    }

    @Override
    public List<ProductResponseDTO> getAllProducts() {
        List<Product> products = productRepository.findAll();
        List<ProductResponseDTO> productResponseDTOS = new ArrayList<>();

        for (Product product : products){
            productResponseDTOS.add(ProductEntityDTOMapper.convertProductToProductResponseDTO(product));
        }
        return productResponseDTOS;
    }

    @Override
    public ProductResponseDTO createProduct(CreateProductRequestDTO createProductRequestDTO) {
        Product product = ProductEntityDTOMapper.convertCreateProductRequestDTOToProduct(createProductRequestDTO);
        Category savedCategory = categoryRepository.findById(createProductRequestDTO.getCategoryId()).orElseThrow(
                () -> new CategoryNotFoundException("Category not found for id:" + createProductRequestDTO.getCategoryId())
        );
        product.setCategory(savedCategory);
        product = productRepository.save(product);
        return ProductEntityDTOMapper.convertProductToProductResponseDTO(product);
    }

    @Override
    public ProductResponseDTO updateProduct(UUID productId, CreateProductRequestDTO createProductRequestDTO) {
        Product product = productRepository.findById(productId).orElseThrow(
                () -> new ProductNotFoundException("Product with given Id not found")
        );
        product.setName(createProductRequestDTO.getName());
        product.setPrice(createProductRequestDTO.getPrice());
        product.setDescription(createProductRequestDTO.getDescription());
        product.setImageURL(createProductRequestDTO.getImageURL());
        Product savedProduct = productRepository.save(product);
        return ProductEntityDTOMapper.convertProductToProductResponseDTO(savedProduct);
    }

    @Override
    public boolean deleteProduct(UUID productId) {
        productRepository.deleteById(productId);
        return true;
    }
}
