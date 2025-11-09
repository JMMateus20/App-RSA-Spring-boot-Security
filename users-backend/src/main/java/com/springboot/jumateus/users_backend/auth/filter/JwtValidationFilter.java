package com.springboot.jumateus.users_backend.auth.filter;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.springboot.jumateus.users_backend.auth.JwtKeyConfig;
import com.springboot.jumateus.users_backend.auth.SimpleGrantedAuthorityJsonCreator;
import com.springboot.jumateus.users_backend.auth.TokenJwtConfig;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;

import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Arrays;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import org.springframework.util.StringUtils;

import java.io.IOException;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class JwtValidationFilter extends BasicAuthenticationFilter {


    public JwtValidationFilter(AuthenticationManager authenticationManager) {
        super(authenticationManager);
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws IOException, ServletException {

        String header=request.getHeader(TokenJwtConfig.HEADER_AUTHORIZATION);
        if (header==null || !StringUtils.hasText(header) || !header.startsWith("Bearer ")){
            chain.doFilter(request, response);
            return;
        }
        String token=header.split(" ")[1];

        try{
            Claims claims = null;
            try {
                claims = Jwts.parser().verifyWith(JwtKeyConfig.jwtPublicKey()).build()
                            .parseSignedClaims(token).getPayload();
            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            } catch (InvalidKeySpecException e) {
                throw new RuntimeException(e);
            }

            String username=claims.getSubject();
            Object authorities=claims.get("authorities");
            Collection<? extends GrantedAuthority> roles= Arrays.asList(new ObjectMapper()
                    .addMixIn(SimpleGrantedAuthority.class, SimpleGrantedAuthorityJsonCreator.class)
                    .readValue(authorities.toString().getBytes(),
                            SimpleGrantedAuthority[].class));
            UsernamePasswordAuthenticationToken upat=new
                    UsernamePasswordAuthenticationToken(username, null, roles);
            SecurityContextHolder.getContext().setAuthentication(upat);
            chain.doFilter(request, response);
        }catch(JwtException e){
            Map<String, String> body=new HashMap<>();
            body.put("error", e.getMessage());
            body.put("message", "El token es inválido");
            response.getWriter().write(new ObjectMapper().writeValueAsString(body));
            response.setContentType(TokenJwtConfig.CONTENT_TYPE);
            response.setStatus(401);
        }

    }
}
