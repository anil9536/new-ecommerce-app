package com.anil.new_ecommerce_app.Dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CategoryRequest {

    @NotBlank
    @Size(min = 2,max = 30,message = "category minLength = 2 ,maxLength = 5 and NotBlank")
    private String categoryName;
}
