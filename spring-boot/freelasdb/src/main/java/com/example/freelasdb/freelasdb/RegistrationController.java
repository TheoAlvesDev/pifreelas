package com.example.freelasdb.freelasdb;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class RegistrationController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String showRegistrationForm() {
        return "register";  // Renderiza o template register.html
    }

    @PostMapping
    public String registerUser(User user) {
        userService.registerUser(user);
        return "redirect:/login";  // Redireciona para a página de login após o registro
    }
}
