package com.restaurant.User;

import com.restaurant.Order.Order;
import jakarta.persistence.*;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "Users")
@Getter
@Setter
public class User implements UserDetails {

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {

        return Collections.singleton(
                new SimpleGrantedAuthority(
                        "ROLE_" + role
                )
        );

    }


    @Override
    public String getUsername() {

        return email;

    }


    @Override
    public boolean isAccountNonExpired() {

        return true;

    }


    @Override
    public boolean isAccountNonLocked() {

        return true;

    }


    @Override
    public boolean isCredentialsNonExpired() {

        return true;

    }


    @Override
    public boolean isEnabled() {

        return true;

    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userID;


    @NotBlank(message = "Full name is required")
    @Column(nullable = false, length = 100)
    private String fullName;


    @Email(message = "Email should be valid")
    @Column(unique = true, length = 100)
    private String email;


    @Column(unique = true, length = 20)
    private String phone;


    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    @Column(nullable = false, length = 255)
    private String password;


    @Column(length = 20)
    private String role;


    // One User can have many Orders

    @OneToMany(mappedBy = "user",
            cascade = CascadeType.ALL,
            orphanRemoval = true)
    private List<Order> orders;

}