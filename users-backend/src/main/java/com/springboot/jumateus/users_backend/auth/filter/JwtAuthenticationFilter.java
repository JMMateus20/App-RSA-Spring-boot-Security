package com.springboot.jumateus.users_backend.auth.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.springboot.jumateus.users_backend.auth.JwtKeyConfig;
import com.springboot.jumateus.users_backend.auth.TokenJwtConfig;
import com.springboot.jumateus.users_backend.entities.User;
import com.springboot.jumateus.users_backend.exceptions.NotFoundExceptionClass;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.crypto.SecretKey;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.*;


public class JwtAuthenticationFilter extends UsernamePasswordAuthenticationFilter {


    private AuthenticationManager authManager;

    public JwtAuthenticationFilter(AuthenticationManager authManager) {
        this.authManager = authManager;
    }

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        String username = null;
        String password = null;

        try {
            User user=new ObjectMapper().readValue(request.getInputStream(), User.class);
            username=user.getUsername();
            password=user.getPassword();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(username,password);
        return this.authManager.authenticate(authToken);
    }

    @Override
    protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse response,
                                            FilterChain chain, Authentication authResult) throws IOException, ServletException {
        org.springframework.security.core.userdetails.User user=
                (org.springframework.security.core.userdetails.User) authResult.getPrincipal();
        String username=user.getUsername();
        boolean isAdmin=authResult.getAuthorities().stream().anyMatch(
                a->a.getAuthority().equals("ROLE_ADMIN"));
        Claims claims=Jwts.claims()
                .add("authorities", new ObjectMapper().writeValueAsString(user.getAuthorities()))
                .add("isAdmin", isAdmin)
                .add("username", username).build();
        String jwt = null;
        try {
            jwt = Jwts.builder()
                    .subject(username)
                    .claims(claims)
                    .signWith(JwtKeyConfig.jwtPrivateKey(), SignatureAlgorithm.RS256)

                    .issuedAt(new Date())
                    .expiration(new Date(System.currentTimeMillis() + 3600000)) //1 hora de vigencia
                    .compact();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        } catch (InvalidKeySpecException e) {
            throw new RuntimeException(e);
        }

        response.addHeader(TokenJwtConfig.HEADER_AUTHORIZATION, "Bearer "+jwt);

        Map<String, String> body=new HashMap<>();
        body.put("token", jwt);
        body.put("username", username);
        body.put("message", "Sesión iniciada con éxito");
        response.getWriter().write(new ObjectMapper().writeValueAsString(body));
        response.setContentType(TokenJwtConfig.CONTENT_TYPE);
        response.setStatus(200);

    }

    @Override
    protected void unsuccessfulAuthentication(HttpServletRequest request, HttpServletResponse response, AuthenticationException failed) throws IOException, ServletException {
        Map<String, String> body=new HashMap<>();
        if (failed instanceof DisabledException) {
            body.put("message", "Usuario deshabilitado, por favor contacte con el administrador");
        }else{
            body.put("message", "Error en el login (username o password incorrectos)");
        }
        body.put("error", failed.getMessage());
        response.getWriter().write(new ObjectMapper().writeValueAsString(body));
        response.setContentType(TokenJwtConfig.CONTENT_TYPE);
        response.setStatus(401);
    }
}
