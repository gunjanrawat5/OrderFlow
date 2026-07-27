package com.gunjan.orderflow.mapper;

import com.gunjan.orderflow.dto.CategoryResponseDTO;
import com.gunjan.orderflow.dto.CreateCategoryRequestDTO;
import com.gunjan.orderflow.dto.ProductResponseDTO;
import com.gunjan.orderflow.entity.Category;
import com.gunjan.orderflow.entity.Product;

import java.util.ArrayList;
import java.util.List;

public class CategoryEntityDTOMapper {
    public static CategoryResponseDTO convertCategoryToCategoryResponseDTO(Category category){

        CategoryResponseDTO categoryResponseDTO = new CategoryResponseDTO();
        categoryResponseDTO.setCategoryId(category.getUuid());
        categoryResponseDTO.setCategoryName(category.getName());
        List<ProductResponseDTO> productResponseDTOS = new ArrayList<>();
        if(!(category.getProducts() == null || category.getProducts().isEmpty())){
            for(Product product : category.getProducts()){
                productResponseDTOS.add(ProductEntityDTOMapper.convertProductToProductResponseDTO(product)
                );
            }
        }
        categoryResponseDTO.setProducts(productResponseDTOS);
        return  categoryResponseDTO;
    }
    public static Category convertCreateCategoryRequestDTOToCategory(CreateCategoryRequestDTO createCategoryRequestDTO){
        Category category = new Category();
        category.setName(createCategoryRequestDTO.getCategoryName());
        return category;
    }
}
