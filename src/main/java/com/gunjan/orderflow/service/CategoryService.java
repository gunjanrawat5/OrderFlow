package com.gunjan.orderflow.service;

import com.gunjan.orderflow.dto.CategoryResponseDTO;
import com.gunjan.orderflow.dto.CreateCategoryRequestDTO;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    List<CategoryResponseDTO> getAllCategories();
    CategoryResponseDTO getCategoryById(UUID categoryId);
    CategoryResponseDTO createCategory(CreateCategoryRequestDTO createCategoryRequestDTO);
    CategoryResponseDTO updateCategory(UUID categoryId, CreateCategoryRequestDTO createCategoryRequestDTO);
    boolean deleteCategory(UUID categoryId);
}
