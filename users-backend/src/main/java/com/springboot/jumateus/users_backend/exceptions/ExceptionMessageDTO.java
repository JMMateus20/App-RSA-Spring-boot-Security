package com.springboot.jumateus.users_backend.exceptions;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ExceptionMessageDTO {


    private String titulo;
    private String detalle;
    private int code;
    private HttpStatus status;
}
