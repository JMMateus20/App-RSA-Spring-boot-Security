package com.springboot.jumateus.users_backend.dto;

import com.springboot.jumateus.users_backend.entities.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO2 {

    private Long id;

    private String name;

    private String lastname;

    private String email;


    private String username;

    private List<Role> roles=new ArrayList<>();

}
