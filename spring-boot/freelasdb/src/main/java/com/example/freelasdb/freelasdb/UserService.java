package com.example.freelasdb.freelasdb;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepository, @Lazy PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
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

        // Define a role padrão como VOLUNTARIO, se não for definida ou se for inválida
        if (user.getRole() == null || !(user.getRole() == User.Role.VOLUNTARIO || user.getRole() == User.Role.CLIENTE)) {
            user.setRole(User.Role.VOLUNTARIO);
        }

        // `dataCriacao` e `ultimoLogin` são definidos automaticamente pelo sistema
        userRepository.save(user);
    }
}
