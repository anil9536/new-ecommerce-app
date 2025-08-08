package com.anil.new_ecommerce_app.exception;

import lombok.AllArgsConstructor;

@AllArgsConstructor
public class ResourceNotFoundException extends RuntimeException
{
    Long categoryId;
    String resource;
    String feild;
    String feildName;

    public ResourceNotFoundException(String resource, String feild,Long categoryId) {
        super(String.format("%s is not found with %s:%d",resource,feild,categoryId));
        this.categoryId = categoryId;
        this.resource = resource;
        this.feild = feild;
    }

    public ResourceNotFoundException(String resource, String feild, String feildName) {
        super(String.format("%s is not found with %s:%s",resource,feild,feildName));
        this.resource = resource;
        this.feild = feild;
        this.feildName = feildName;
    }

    public ResourceNotFoundException() {
    }
}
