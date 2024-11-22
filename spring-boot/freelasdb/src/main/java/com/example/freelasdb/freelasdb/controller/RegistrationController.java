package com.example.freelasdb.freelasdb.controller;

import com.example.freelasdb.freelasdb.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.web.bind.annotation.RequestMapping;

import com.example.freelasdb.freelasdb.service.UserService;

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
        System.out.println("Dados recebidos: " + user); // Log para verificar o que foi recebido
        System.out.println("Email recebido: " + user.getEmail()); 
        userService.registerUser(user);
        return "redirect:/login";  // Redireciona para a página de login após o registro
    }
}
