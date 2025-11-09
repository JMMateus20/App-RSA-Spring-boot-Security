package com.springboot.jumateus.users_backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserUpdateRequestDTO {

    @NotBlank(message = "no puede ser vacío")
    private String name;
    @NotBlank(message = "no puede ser vacío")
    private String lastname;
    @NotBlank(message = "no puede ser vacío")
    @Size(min = 8, message = "debe tener mínimo 8 caracteres")
    private String username;

    private boolean admin;
}
