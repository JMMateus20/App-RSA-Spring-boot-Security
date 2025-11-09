package com.springboot.jumateus.users_backend.services;

import com.springboot.jumateus.users_backend.entities.User;
import com.springboot.jumateus.users_backend.exceptions.NotFoundExceptionClass;
import com.springboot.jumateus.users_backend.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@AllArgsConstructor
public class JpaUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    @Override
    public UserDetails loadUserByUsername(String username) throws RuntimeException {
        User userBD=this.userRepository.findByUsername(username).orElseThrow(
                ()->new NotFoundExceptionClass("El username " + username + " no está registrado en el sistema"));

        List<SimpleGrantedAuthority> authorities=userBD.getRoles().stream()
                .map(r->new SimpleGrantedAuthority(r.getName())).toList();

        return new org.springframework.security.core.userdetails.User(username,
                userBD.getPassword(), true, true,
                true, true, authorities);

    }
}
