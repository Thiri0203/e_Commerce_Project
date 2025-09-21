package com.ecommerce.sb_ecom.exceptions;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class APIException extends RuntimeException {
    private static final long serialVersionUID =1L;

    public APIException() {
    }

    public APIException(String message) {
        super(message);
    }
}
