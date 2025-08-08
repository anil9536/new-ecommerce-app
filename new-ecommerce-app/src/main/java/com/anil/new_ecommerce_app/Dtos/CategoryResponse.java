package com.anil.new_ecommerce_app.Dtos;

import com.anil.new_ecommerce_app.entity.Category;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CategoryResponse
{
    private List<CategoryDto> categoryDtoList;
    private Integer pageNumber;
    private Integer pageSize;
    private Integer totalElements;
    private Integer totalPages;
}
