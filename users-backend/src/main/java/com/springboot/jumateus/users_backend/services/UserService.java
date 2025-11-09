package com.springboot.jumateus.users_backend.services;

import com.springboot.jumateus.users_backend.dto.UserDTO;
import com.springboot.jumateus.users_backend.dto.UserResponseDTO;
import com.springboot.jumateus.users_backend.dto.UserUpdateRequestDTO;
import com.springboot.jumateus.users_backend.entities.Role;
import com.springboot.jumateus.users_backend.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;

import java.util.List;
import java.util.Map;

public interface UserService {

    ResponseEntity<?> createUser(User user, BindingResult result);

    ResponseEntity<Page<UserResponseDTO>> findAllUsers(Pageable pageable);

    ResponseEntity<Map<String, Object>> findById(Long id);

    ResponseEntity<?> updateUser(Long id, UserUpdateRequestDTO user, BindingResult result);

    ResponseEntity<Map<String, Object>> deleteUser(Long id);

    ResponseEntity<Map<String, Object>> agregarRoles(List<Role> roles, Long idUser);

    ResponseEntity<Map<String, Object>> eliminarRol(Long idUser, Long idRole);
}
