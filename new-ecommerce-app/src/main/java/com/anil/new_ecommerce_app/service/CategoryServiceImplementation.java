package com.anil.new_ecommerce_app.service;

import com.anil.new_ecommerce_app.Dtos.CategoryDto;
import com.anil.new_ecommerce_app.Dtos.CategoryRequest;
import com.anil.new_ecommerce_app.Dtos.CategoryResponse;
import com.anil.new_ecommerce_app.entity.Category;
import com.anil.new_ecommerce_app.exception.ApiException;
import com.anil.new_ecommerce_app.exception.ResourceNotFoundException;
import com.anil.new_ecommerce_app.repository.CategoryRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImplementation implements CategoryService{
    @Autowired
    CategoryRepository categoryRepository;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public CategoryDto createCategory(CategoryRequest categoryRequest) {
        Category category = modelMapper.map(categoryRequest,Category.class);
        Category savedCategory  = categoryRepository.save(category);
        return modelMapper.map(savedCategory,CategoryDto.class);
    }

    @Override
    public CategoryDto getCategoryById(Long categoryId){
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() ->new ResourceNotFoundException("category","categoryId",categoryId));

        return modelMapper.map(category,CategoryDto.class);
    }

    @Override
    public CategoryResponse getAllCategory(int pageNo, int pageSize, String sortBy, String sortOrder) {
        Sort sortByAnyOrder = sortOrder.equalsIgnoreCase("asc")
                ?Sort.by(sortBy).ascending()
                :Sort.by(sortBy).descending();
        Pageable page = PageRequest.of(pageNo,pageSize,sortByAnyOrder);
        Page<Category> categoryPage = categoryRepository.findAll(page);
        List<Category> categoryList = categoryPage.getContent();
        if(categoryList.isEmpty())
            throw new ApiException("No Category created till now");
        List<CategoryDto> categoryListDto = categoryList.stream().map(category ->modelMapper.map(category,CategoryDto.class)).toList();

        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setCategoryDtoList(categoryListDto);
        categoryResponse.setPageNumber(categoryPage.getNumber());
        categoryResponse.setPageSize(categoryPage.getSize());
        categoryResponse.setTotalElements((int)categoryPage.getTotalElements());
        categoryResponse.setTotalPages(categoryPage.getTotalPages());
        return categoryResponse;
    }

    @Override
    public CategoryDto updateCategory(Long categoryId, CategoryRequest categoryRequest) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() ->new ResourceNotFoundException("category","categoryId",categoryId));

        category.setCategoryName(categoryRequest.getCategoryName());
        categoryRepository.save(category);
        return modelMapper.map(category,CategoryDto.class);
    }

    @Override
    public CategoryDto deleteCategory(Long categoryId) {
        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(() ->new ResourceNotFoundException("category","categoryId",categoryId));

        categoryRepository.deleteById(categoryId);
        return modelMapper.map(category,CategoryDto.class);
    }
}
