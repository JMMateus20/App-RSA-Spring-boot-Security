package com.springboot.jumateus.users_backend.repository;

import com.springboot.jumateus.users_backend.dto.UserDTO;
import com.springboot.jumateus.users_backend.dto.UserResponseDTO;
import com.springboot.jumateus.users_backend.entities.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {


    /*@Query("SELECT new com.springboot.jumateus.users_backend.dto.UserResponseDTO(u.id, u.name, u.lastname, u.email, u.username) " +
            "FROM User u ORDER BY u.name ASC")
    Page<UserResponseDTO> findAllUsers(Pageable pageable);*/


    Page<User> findAll(Pageable pageable);

    Optional<User> findByUsername(String username);
}
