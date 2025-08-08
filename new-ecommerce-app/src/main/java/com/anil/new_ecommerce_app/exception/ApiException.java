package com.anil.new_ecommerce_app.exception;

public class ApiException extends RuntimeException
{
    private static final Long SerailVersionUUId = 1L;
    public ApiException(String msg)
    {
        super(msg);
    }

    public ApiException()
    {

    }


}
