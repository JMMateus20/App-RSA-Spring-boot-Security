package com.springboot.jumateus.users_backend.exceptions;

import org.springframework.http.HttpStatus;

public class DataIntegrityViolationExceptionClass extends BusinessRulesException{


    public DataIntegrityViolationExceptionClass(String message) {
        super(message, "DataIntegrityViolationException", HttpStatus.BAD_REQUEST);
    }
}
