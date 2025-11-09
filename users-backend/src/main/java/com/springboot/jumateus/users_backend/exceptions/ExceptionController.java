package com.springboot.jumateus.users_backend.exceptions;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionController {

    @ExceptionHandler(NotFoundExceptionClass.class)
    public ResponseEntity<ExceptionMessageDTO> returnNotFoundException(NotFoundExceptionClass e){
        return new ResponseEntity<>(this.createExceptionResponseDTO(e), e.getStatus());
    }

    @ExceptionHandler(DataIntegrityViolationExceptionClass.class)
    public ResponseEntity<ExceptionMessageDTO> returnDataIntegrityViolationException(DataIntegrityViolationExceptionClass e){
        return new ResponseEntity<>(this.createExceptionResponseDTO(e), e.getStatus());
    }


    private ExceptionMessageDTO createExceptionResponseDTO(BusinessRulesException e){
        return new ExceptionMessageDTO(e.getTitulo(), e.getMessage(), e.getStatus().value(), e.getStatus());
    }
}
