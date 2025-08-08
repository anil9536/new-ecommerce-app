package com.anil.new_ecommerce_app.app_config;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor  public class ApiResponse
{
    private String message;
    private boolean status;
}
