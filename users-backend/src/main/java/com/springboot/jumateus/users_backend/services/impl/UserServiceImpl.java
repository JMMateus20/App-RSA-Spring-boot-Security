package com.springboot.jumateus.users_backend.services.impl;


import com.springboot.jumateus.users_backend.dto.UserResponseDTO;
import com.springboot.jumateus.users_backend.dto.UserResponseDTO2;
import com.springboot.jumateus.users_backend.dto.UserUpdateRequestDTO;
import com.springboot.jumateus.users_backend.entities.Role;
import com.springboot.jumateus.users_backend.entities.User;
import com.springboot.jumateus.users_backend.exceptions.DataIntegrityViolationExceptionClass;
import com.springboot.jumateus.users_backend.exceptions.NotFoundExceptionClass;
import com.springboot.jumateus.users_backend.repository.RoleRepository;
import com.springboot.jumateus.users_backend.repository.UserRepository;
import com.springboot.jumateus.users_backend.services.UserService;
import com.springboot.jumateus.users_backend.services.ValidationService;
import lombok.AllArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import java.util.*;
import java.util.function.Consumer;


@AllArgsConstructor
@Service
public class UserServiceImpl implements UserService{


    private final UserRepository userRep;

    private final RoleRepository roleRep;

    private final PasswordEncoder passwordEncoder;



    @Transactional
    @Override
    public ResponseEntity<?> createUser(User user, BindingResult result) {
        if (result.hasErrors()){
            return ValidationService.validar(result);
        }

        Map<String, Object> respuesta=new HashMap<>();
        user.setPassword(this.passwordEncoder.encode(user.getPassword()));

        this.asignarRoles(user);
        try{
            User userNew=this.userRep.save(user);
            respuesta.put("Message", "Usuario registrado con éxito");
            respuesta.put("User", new UserResponseDTO(userNew.getId(), userNew.getName(),
                    userNew.getLastname(), userNew.getEmail(), userNew.getUsername(), user.isAdmin()));

        }catch(DataIntegrityViolationException e){

            String mensaje= e.getMostSpecificCause().getMessage();
            if (mensaje.contains("username")){
                throw new DataIntegrityViolationExceptionClass("El nombre de usuario '" + user.getUsername() + "' ya está siendo utilizado.");
            }
            if (mensaje.contains("email")){
                throw new DataIntegrityViolationExceptionClass("El email '" + user.getEmail() + "' ya está siendo utilizado.");
            }
        }

        return new ResponseEntity<>(respuesta, HttpStatus.CREATED);
    }

    private void asignarRoles(User user) {
        Role roleUser=this.roleRep.findByName("ROLE_USER").orElseThrow();
        Role roleAdmin=this.roleRep.findByName("ROLE_ADMIN").orElseThrow();
        if (!user.getRoles().contains(roleUser)) {
            user.getRoles().add(roleUser);
        }
        if (user.isAdmin()){
            if (!user.getRoles().contains(roleAdmin)) {
                user.getRoles().add(roleAdmin);
            }
        }else{
            user.getRoles().remove(roleAdmin);
        }
    }

    @Transactional(readOnly = true)
    @Override
    public ResponseEntity<Page<UserResponseDTO>> findAllUsers(Pageable pageable) {

        Page<UserResponseDTO> users=this.userRep.findAll(pageable).map(u->{
            boolean isAdmin=u.getRoles().stream().anyMatch(r->r.getName().equals("ROLE_ADMIN"));
            return new UserResponseDTO(u.getId(),
                    u.getName(),
                    u.getLastname(),
                    u.getEmail(),
                    u.getUsername(),
                    isAdmin);
        });


        return ResponseEntity.ok(users);
    }

    @Transactional(readOnly = true)
    @Override
    public ResponseEntity<Map<String, Object>> findById(Long id) {

        Map<String, Object> respuesta=new HashMap<>();

        User userBD=this.userRep.findById(id).orElseThrow(
                ()->new NotFoundExceptionClass("Usuario con id " + id + " no encontrado"));

        if (userBD.getRoles().stream().anyMatch(r->r.getName().equals("ROLE_ADMIN"))){
            userBD.setAdmin(true);
        }

        respuesta.put("User", new UserResponseDTO(userBD.getId(), userBD.getName(),
                userBD.getLastname(), userBD.getEmail(), userBD.getUsername(), userBD.isAdmin()));
        return ResponseEntity.ok(respuesta);

    }

    @Transactional
    @Override
    public ResponseEntity<?> updateUser(Long id, UserUpdateRequestDTO user, BindingResult result) {
        if (result.hasErrors()){
            return ValidationService.validar(result);
        }

        Map<String, Object> respuesta=new HashMap<>();

        User userBD=this.userRep.findById(id).orElseThrow(
                ()->new NotFoundExceptionClass("Usuario con id " + id + " no encontrado"));


        userBD.setName(user.getName());
        userBD.setLastname(user.getLastname());
        userBD.setUsername(user.getUsername());
        userBD.setAdmin(user.isAdmin());
        this.asignarRoles(userBD);
        respuesta.put("Message", "Usuario modificado con exito");
        try{
            User userUpdated=this.userRep.save(userBD);
            respuesta.put("User", new UserResponseDTO(userUpdated.getId(), userUpdated.getName(),
                    userUpdated.getLastname(), userUpdated.getEmail(), userUpdated.getUsername(), userBD.isAdmin()));
            this.userRep.flush();
        }catch(DataIntegrityViolationException e){
            throw new DataIntegrityViolationExceptionClass("El nombre de usuario '" + user.getUsername() + "' ya está siendo utilizado.");
        }

        return new ResponseEntity<>(respuesta, HttpStatus.OK);
    }

    @Transactional
    @Override
    public ResponseEntity<Map<String, Object>> deleteUser(Long id) {
        Map<String, Object> respuesta=new HashMap<>();


        User userBD=this.userRep.findById(id).orElseThrow(
                ()->new NotFoundExceptionClass("Usuario con id " + id + " no encontrado"));
        this.userRep.delete(userBD);

        respuesta.put("Message", "Usuario eliminado con éxito");
        return ResponseEntity.ok(respuesta);

    }

    @Transactional
    @Override
    public ResponseEntity<Map<String, Object>> agregarRoles(List<Role> roles, Long idUser) {
        Map<String, Object> respuesta=new HashMap<>();
        User userBD=this.userRep.findById(idUser).orElseThrow(
                ()->new NotFoundExceptionClass("Usuario con id " + idUser + " no encontrado"));
        userBD.getRoles().addAll(roles);
        User updatedUser=this.userRep.save(userBD);
        respuesta.put("Message", "Roles registrados con éxito");
        respuesta.put("user", new UserResponseDTO2(updatedUser.getId(), updatedUser.getName(),
                updatedUser.getLastname(), updatedUser.getEmail(), updatedUser.getUsername(), updatedUser.getRoles()));
        return ResponseEntity.ok(respuesta);

    }

    @Transactional
    @Override
    public ResponseEntity<Map<String, Object>> eliminarRol(Long idUser, Long idRole) {
        User userBD=this.userRep.findById(idUser).orElseThrow(
                ()->new NotFoundExceptionClass("Usuario con id " + idUser + " no encontrado"));
        Role roleBD=this.roleRep.findById(idRole).orElseThrow(
                ()->new NotFoundExceptionClass("Rol con id " + idRole + " no encontrado"));
        if (!userBD.getRoles().contains(roleBD)) {
            return ResponseEntity.badRequest().body(Collections
                    .singletonMap("Error", "El usuario no posee el rol " + roleBD.getName()));
        }
        userBD.getRoles().remove(roleBD);
        User userUpdated=this.userRep.save(userBD);
        return ResponseEntity.ok(Collections.singletonMap("User", new UserResponseDTO2(userUpdated.getId(), userUpdated.getName(),
                userUpdated.getLastname(), userUpdated.getEmail(), userUpdated.getUsername(), userUpdated.getRoles())));

    }


}
