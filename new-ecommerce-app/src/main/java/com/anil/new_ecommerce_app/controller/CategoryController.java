package com.anil.new_ecommerce_app.controller;

import com.anil.new_ecommerce_app.Dtos.CategoryDto;
import com.anil.new_ecommerce_app.Dtos.CategoryRequest;
import com.anil.new_ecommerce_app.Dtos.CategoryResponse;
import com.anil.new_ecommerce_app.app_config.AppConstants;
import com.anil.new_ecommerce_app.service.CategoryService;
import jakarta.persistence.Entity;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

    @Autowired
    CategoryService categoryService;
    @PostMapping("/admin/category")
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CategoryRequest categoryRequest) {
        CategoryDto categoryDto = categoryService.createCategory(categoryRequest);
        return new ResponseEntity<>(categoryDto, HttpStatus.CREATED);
    }

    @GetMapping("/public/categories/getall")
    public ResponseEntity<CategoryResponse> getAllCategory(@RequestParam(name = "pageNo" , defaultValue =  AppConstants.PAGENUMBER ,required = false)Integer pageNo,
                                                              @RequestParam(name = "pageSize",defaultValue = AppConstants.PAGESIZE ,required = false)Integer pageSize,
                                                           @RequestParam(name = "sortBy",defaultValue = AppConstants.SORT_CATEGORIES_BY,required = false)String sortBy,
                                                           @RequestParam(name = "sortOrder",defaultValue = AppConstants.SORT_CATEGORIES_BY,required = false)String sortOrder)
    {
        CategoryResponse categoryResponse = categoryService.getAllCategory(pageNo,pageSize,sortBy,sortOrder);
        return new ResponseEntity<>(categoryResponse, HttpStatus.OK);
    }

    @GetMapping("/public/categories")
    public ResponseEntity<CategoryDto> gerCategoryById(@RequestParam("id") Long id) {
        CategoryDto categoryDto = categoryService.getCategoryById(id);
        return new ResponseEntity<>(categoryDto, HttpStatus.OK);
    }

    @PutMapping("/admin/categories")
    public ResponseEntity<CategoryDto> updateCategory(@RequestParam("id") Long categoryId,
                                                           @Valid @RequestBody CategoryRequest categoryRequest){
        CategoryDto categoryDto = categoryService.updateCategory(categoryId,categoryRequest);
        return new ResponseEntity<>(categoryDto, HttpStatus.OK);
    }

    @DeleteMapping("/admin/categories")
    public ResponseEntity<CategoryDto> deleteCategory(@RequestParam("id") Long categoryId){
        CategoryDto categoryDto = categoryService.deleteCategory(categoryId);
        return new ResponseEntity<>(categoryDto, HttpStatus.OK);
    }



}
