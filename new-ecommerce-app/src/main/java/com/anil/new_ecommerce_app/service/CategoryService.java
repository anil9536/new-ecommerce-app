package com.anil.new_ecommerce_app.service;

import com.anil.new_ecommerce_app.Dtos.CategoryDto;
import com.anil.new_ecommerce_app.Dtos.CategoryRequest;
import com.anil.new_ecommerce_app.Dtos.CategoryResponse;

public interface CategoryService {
    CategoryDto createCategory(CategoryRequest categoryRequest);

    CategoryResponse getAllCategory(int pageNo, int pageSize, String sortBy, String sortOrder);

    CategoryDto updateCategory(Long categoryId, CategoryRequest categoryRequest);

    CategoryDto deleteCategory(Long categoryId);

    CategoryDto getCategoryById(Long categoryId);
}
