package com.example.freelasdb.freelasdb.controller;

import org.springframework.stereotype.Controller;

import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LoginController {

    @PostMapping("/login")
    public String loginPage() {
        return "login"; // Nome da página de login (ex.: login.html em templates)
    }
}
