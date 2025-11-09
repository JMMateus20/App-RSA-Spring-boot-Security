package com.springboot.jumateus.users_backend.services;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface ValidationService {


    static ResponseEntity<Map<String, String>> validar(BindingResult result){
        Map<String, String> errores=new HashMap<>();
        result.getFieldErrors().forEach(e->errores.put(e.getField(),
                "El campo '" + e.getField() + "' " + e.getDefaultMessage()));
        return new ResponseEntity<>(errores, HttpStatus.BAD_REQUEST);
    }

}
