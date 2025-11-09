package com.springboot.jumateus.users_backend.exceptions;

import org.springframework.http.HttpStatus;

import java.util.NoSuchElementException;

public class NotFoundExceptionClass extends BusinessRulesException {



    public NotFoundExceptionClass(String message) {
        super(message, "NoSuchElementException", HttpStatus.NOT_FOUND);
    }
}
