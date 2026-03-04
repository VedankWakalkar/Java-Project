package com.ecommerce.project.exceptions;

public class APIExceptions extends RuntimeException{
    private static final long serialVersionUID = 1L;

    public APIExceptions( String s) {
        super(s);
    }

}
