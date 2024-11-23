package com.example.freelasdb.freelasdb.service;





import javax.crypto.SecretKey;

import com.example.freelasdb.freelasdb.model.CustomUserDetails;
import com.example.freelasdb.freelasdb.model.User;
import com.example.freelasdb.freelasdb.util.AES;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


import com.example.freelasdb.freelasdb.repository.UserRepository;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final SecretKey secretKey;

    public UserService(UserRepository userRepository, @Lazy PasswordEncoder passwordEncoder, @Qualifier ("aesSecretKey")SecretKey secretKey) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.secretKey = secretKey;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
        .orElseThrow(() -> new UsernameNotFoundException("Email não encontrado: " + email));
       
        System.out.println("Usuário encontrado: " + user.getEmail());
        System.out.println("Role do usuário: " + user.getRole());
       ;
        return new CustomUserDetails(
            user.getEmail(),
            user.getSenha(),
            user.getAuthorities(),
            user.getId(),
            user.getCpfCnpj()
        );
    }

    public User buscarUsuarioPorId(Long id){
        return userRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Usuário não encontrado com o ID: " + id));
    }

    public void registerUser(User user) {
        
        System.out.println("Nome: " + user.getNome());
        System.out.println("Email: " + user.getEmail());
        System.out.println("Senha: " + user.getSenha());
        System.out.println("CPF/CNPJ: " + user.getCpfCnpj());
        validateUserInput(user);
        
    

        // Hash da senha
        user.setSenha(passwordEncoder.encode(user.getSenha()));

        // Criptografia do CPF/CNPJ
        try {
            user.setCpfCnpj(AES.encrypt(user.getCpfCnpj(), secretKey));
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criptografar CPF/CNPJ", e);
        }

        // Define a role padrão
        if (user.getRole() == null) {
            user.setRole(User.Role.ROLE_USER);
        }

        userRepository.save(user);
    }
    public User buscarUsuarioPorEmail(String email) {
        return userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com email: " + email));
    }

    public String getDecryptedCpfCnpj(User user) {
        try {
            return AES.decrypt(user.getCpfCnpj(), secretKey);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao descriptografar CPF/CNPJ", e);
        }
    }

    private void validateUserInput(User user) {
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new IllegalArgumentException("O e-mail do usuário não pode ser nulo ou vazio.");
        }
        if (user.getSenha() == null || user.getSenha().isBlank()) {
            throw new IllegalArgumentException("A senha do usuário não pode ser nula ou vazia.");
        }
        if (user.getCpfCnpj() == null || user.getCpfCnpj().isBlank()) {
            throw new IllegalArgumentException("O CPF/CNPJ do usuário não pode ser nulo ou vazio.");
        }
    }
}
