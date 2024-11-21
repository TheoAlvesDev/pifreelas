package com.example.freelasdb.freelasdb.service;

import java.util.List;

import javax.crypto.SecretKey;
import com.example.freelasdb.freelasdb.model.User;
import com.example.freelasdb.freelasdb.util.AES;

import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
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

    public UserService(UserRepository userRepository, @Lazy PasswordEncoder passwordEncoder, SecretKey secretKey) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.secretKey = secretKey;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new UsernameNotFoundException("Email não encontrado: " + email);
        }

        System.out.println("Usuário encontrado: " + user);
        System.out.println("Role do usuário: " + user.getRole());

        // Converte a role do banco em GrantedAuthority
        String role = user.getRole().name(); // Não precisa de getWithPrefix
        List<GrantedAuthority> authorities = List.of(new SimpleGrantedAuthority(role));

        return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getSenha(),
            authorities
        );
    }

    public void registerUser(User user) {
        // Validações de entrada
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            throw new IllegalArgumentException("O e-mail do usuário não pode ser nulo ou vazio.");
        }
        if (user.getSenha() == null || user.getSenha().isBlank()) {
            throw new IllegalArgumentException("A senha do usuário não pode ser nula ou vazia.");
        }
        if (user.getCpfCnpj() == null || user.getCpfCnpj().isBlank()) {
            throw new IllegalArgumentException("O CPF/CNPJ do usuário não pode ser nulo ou vazio.");
        }

        // Hash da senha
        String hashedPassword = passwordEncoder.encode(user.getSenha());
        user.setSenha(hashedPassword);

        // Criptografia do CPF/CNPJ
        try {
            String encryptedCpfCnpj = AES.encrypt(user.getCpfCnpj(), secretKey);
            user.setCpfCnpj(encryptedCpfCnpj);
        } catch (Exception e) {
            throw new RuntimeException("Error ao criptografar CPF/CNPJ", e);
        }

        // Define a role padrão como ROLE_USER, se não for definida ou se for inválida
        if (user.getRole() == null) {
            user.setRole(User.Role.ROLE_USER);
        }

        System.out.println("===============================================");
        System.out.println("[DEBUG] Registrando usuário com a role: " + user.getRole());
        System.out.println("[DEBUG] Valor de role original (enum): '" + user.getRole() + "'");

        // Salva o usuário no banco
        userRepository.save(user);
    }

    public String getDecryptedCpfCnpj(User user) {
        try {
            return AES.decrypt(user.getCpfCnpj(), secretKey);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao descriptografar CPF/CNPJ", e);
        }
    }
}
