package com.anil.new_ecommerce_app.app_config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration

public class MapperClass
{

    @Bean
    public ModelMapper modelMapper()
    {
        return new ModelMapper();
    }
}
