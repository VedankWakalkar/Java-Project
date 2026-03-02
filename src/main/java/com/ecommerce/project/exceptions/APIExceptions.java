package com.ecommerce.project.exceptions;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class APIExceptions extends RuntimeException{
    private static final long serialVersionUID = 1L;

    public APIExceptions( String s) {
        super(s);
    }

}
