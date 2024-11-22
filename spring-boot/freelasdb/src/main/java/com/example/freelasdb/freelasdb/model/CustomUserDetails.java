package com.example.freelasdb.freelasdb.model;

import java.util.Collection;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.User;


public class CustomUserDetails extends User {

   
    private final long id;
    private final String cpfCnpj;

    public CustomUserDetails(String email, String password, Collection<? extends GrantedAuthority> authorities, long id, String cpfCnpj) {
        super(email, password, authorities);
        this.id = id;
        this.cpfCnpj = cpfCnpj;
    }

    // Métodos adicionais para acessar informações específicas do usuário
    public Long getId() {
        return id;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    

    // A classe pai (org.springframework.security.core.userdetails.User) já implementa os seguintes métodos:
    // - getUsername()
    // - getPassword()
    // - getAuthorities()
    // - isAccountNonExpired()
    // - isAccountNonLocked()
    // - isCredentialsNonExpired()
    // - isEnabled()
}
