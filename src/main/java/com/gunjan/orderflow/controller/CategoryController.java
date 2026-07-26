package com.gunjan.orderflow.controller;

import com.gunjan.orderflow.dto.CategoryResponseDTO;
import com.gunjan.orderflow.dto.CreateCategoryRequestDTO;
import com.gunjan.orderflow.entity.Category;
import com.gunjan.orderflow.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/category")
public class CategoryController {
    
    @Autowired
    private CategoryService categoryService;

    @GetMapping("/")
    public ResponseEntity<List<CategoryResponseDTO>> getAllCategorys(){
        return ResponseEntity.ok(categoryService.getAllCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> getCategoryById(@PathVariable("id") UUID id){
        return ResponseEntity.ok(categoryService.getCategoryById(id));
    }

    @PostMapping("/")
    public ResponseEntity<CategoryResponseDTO> createCategory(@RequestBody CreateCategoryRequestDTO createCategoryRequestDTO){
        return ResponseEntity.ok(categoryService.createCategory(createCategoryRequestDTO));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CategoryResponseDTO> updatecategory(@PathVariable("id") UUID id, @RequestBody CreateCategoryRequestDTO createcategoryRequestDTO){
        return ResponseEntity.ok(categoryService.updateCategory(id,createcategoryRequestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deletecategory(@PathVariable("id") UUID id){
        return ResponseEntity.ok(categoryService.deleteCategory(id));
    }

}
