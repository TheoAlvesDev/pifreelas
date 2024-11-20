package com.example.freelasdb.freelasdb.service;



import javax.crypto.SecretKey;
import com.example.freelasdb.freelasdb.model.User;
import com.example.freelasdb.freelasdb.util.AES;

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
        return user;  // Certifique-se de que User implementa UserDetails
    }

    public void registerUser(User user) {
        // Hasheia a senha antes de salvar no banco de dados
        String hashedPassword = passwordEncoder.encode(user.getSenha());
        user.setSenha(hashedPassword);

        try{
            String encryptedCpfCnpj = AES.encrypt(user.getCpfCnpj(), secretKey);
            user.setCpfCnpj(encryptedCpfCnpj);
        } catch(Exception e ){
            throw new RuntimeException("Error ao criptografar CPF/CNPJ", e );
        }

        // Define a role padrão como User, se não for definida ou se for inválida
        if (user.getRole() == null) {
            user.setRole(User.Role.user);
        }

        // `dataCriacao` e `ultimoLogin` são definidos automaticamente pelo sistema
        userRepository.save(user);
    }

    public String getDecryptedCpfCnpj(User user){
        try{
            return AES.decrypt(user.getCpfCnpj(), secretKey);
        } catch (Exception e){
            throw new RuntimeException("Erro ao descriptografar CPF/CNPJ", e);
        }
    }


}
