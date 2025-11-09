package com.springboot.jumateus.users_backend.entities;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;
import java.util.ArrayList;


@Data
@NoArgsConstructor
@Entity
@Table(name = "users")
public class User{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Long id;

    @NotBlank(message="no puede ser vacío")
    private String name;
    @NotBlank(message="no puede ser vacío")
    private String lastname;
    @NotBlank(message="no puede ser vacío")
    @Email(message = "debe ser un email válido")
    @Column(unique = true, nullable = false)
    private String email;
    @NotBlank(message = "no puede ser vacío")
    @Size(min = 8, message = "debe tener mínimo 8 caracteres")
    @Column(unique = true, nullable = false)
    private String username;

    @NotBlank(message = "no puede ser vacío")
    @Size(min = 6, message = "debe tener mínimo 6 caracteres")
    private String password;

    @Transient //campo no mapeado a la tabla, no esta en la tabla users, no es persistente
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private boolean admin=false;

    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    @JsonIgnoreProperties({"handler", "hibernateLazyInitializer"})
    @ManyToMany(cascade = {CascadeType.PERSIST, CascadeType.MERGE}, fetch = FetchType.LAZY)
    @JoinTable(
            name = "user_roles",
            joinColumns = @JoinColumn(name="user_id"),
            inverseJoinColumns = @JoinColumn(name="role_id"),
            uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "role_id"}))
    private List<Role> roles=new ArrayList<>();

    public User(String name, String lastname, String email, String username, String password) {
        this.name = name;
        this.lastname = lastname;
        this.email = email;
        this.username = username;
        this.password = password;

    }


    public void agregarRol(Role role){
        this.roles.add(role);
    }
}
