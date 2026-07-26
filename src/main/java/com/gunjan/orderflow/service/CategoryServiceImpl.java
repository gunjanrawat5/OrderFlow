package com.gunjan.orderflow.service;

import com.gunjan.orderflow.dto.CategoryResponseDTO;
import com.gunjan.orderflow.dto.CreateCategoryRequestDTO;
import com.gunjan.orderflow.entity.Category;
import com.gunjan.orderflow.exception.CategoryNotFoundException;
import com.gunjan.orderflow.mapper.CategoryEntityDTOMapper;
import com.gunjan.orderflow.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class CategoryServiceImpl implements CategoryService
{
    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<CategoryResponseDTO> getAllCategories() {
        List<CategoryResponseDTO> categoryResponseDTOs = new ArrayList<>();
        List<Category> categories = categoryRepository.findAll();
        for(Category category : categories){
           categoryResponseDTOs.add(CategoryEntityDTOMapper.convertCategoryToCategoryResponseDTO(category));
        }
        return categoryResponseDTOs;
    }

    @Override
    public CategoryResponseDTO getCategoryById(UUID categoryId) {
        Category category = new Category();
        category = categoryRepository.findById(categoryId).orElseThrow(
                ()-> new CategoryNotFoundException("Category with given id does not exist")
        );
        return CategoryEntityDTOMapper.convertCategoryToCategoryResponseDTO(category);
    }

    @Override
    public CategoryResponseDTO createCategory(CreateCategoryRequestDTO createCategoryRequestDTO) {
        Category category = new Category();
        category = CategoryEntityDTOMapper.convertCreateCategoryRequestDTOToCategory(createCategoryRequestDTO);
        Category savedCategory = categoryRepository.save(category);
        return CategoryEntityDTOMapper.convertCategoryToCategoryResponseDTO(savedCategory);
    }

    @Override
    public CategoryResponseDTO updateCategory(UUID categoryId, CreateCategoryRequestDTO createCategoryRequestDTO) {
        Category category = categoryRepository.findById(categoryId).orElseThrow(
                () -> new CategoryNotFoundException("Category with given id not found")
        );
        category.setName(createCategoryRequestDTO.getCategoryName());
        Category savedCategory = categoryRepository.save(category);
        return CategoryEntityDTOMapper.convertCategoryToCategoryResponseDTO(savedCategory);
    }

    @Override
    public boolean deleteCategory(UUID categoryId) {
        categoryRepository.deleteById(categoryId);
        return true;
    }
}
