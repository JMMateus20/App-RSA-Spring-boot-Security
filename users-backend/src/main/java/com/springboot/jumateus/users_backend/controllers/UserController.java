package com.springboot.jumateus.users_backend.controllers;

import com.springboot.jumateus.users_backend.dto.UserDTO;
import com.springboot.jumateus.users_backend.dto.UserResponseDTO;
import com.springboot.jumateus.users_backend.dto.UserUpdateRequestDTO;
import com.springboot.jumateus.users_backend.entities.Role;
import com.springboot.jumateus.users_backend.entities.User;
import com.springboot.jumateus.users_backend.services.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;


@AllArgsConstructor
@RequestMapping("/users")
@RestController
public class UserController {

    private final UserService userService;

    @PostMapping("/save")
    public ResponseEntity<?> saveUser(@Valid @RequestBody User user, BindingResult result){
        return this.userService.createUser(user, result);
    }

    @GetMapping
    public ResponseEntity<Page<UserResponseDTO>> findAllUsers(@RequestParam Integer page){
        return this.userService.findAllUsers(PageRequest.of(page, 2));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> findById(@PathVariable Long id){
        return this.userService.findById(id);
    }

    @PatchMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Long id, @Valid @RequestBody UserUpdateRequestDTO dto, BindingResult result){
        return this.userService.updateUser(id, dto, result);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Map<String, Object>> deleteUser(@PathVariable Long id){
        return this.userService.deleteUser(id);
    }

    @PutMapping("/addRoles/{idUser}")
    public ResponseEntity<Map<String, Object>> agregarRoles(@RequestBody List<Role> roles,@PathVariable Long idUser){
        return this.userService.agregarRoles(roles, idUser);
    }

    @DeleteMapping("/deleteRole")
    public ResponseEntity<Map<String, Object>> eliminarRole
            (@RequestParam("user") Long idUser,@RequestParam("role") Long idRole){
        return this.userService.eliminarRol(idUser, idRole);
    }

}
