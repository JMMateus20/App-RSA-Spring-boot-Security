package com.springboot.jumateus.users_backend.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class BusinessRulesException extends RuntimeException {

    private String titulo;

    private HttpStatus status;

    public BusinessRulesException(String message, String titulo, HttpStatus status) {
        super(message);
        this.titulo = titulo;
        this.status = status;
    }

    public BusinessRulesException(String message, Throwable cause) {
        super(message, cause);
    }


}
