package com.example.freelasdb.freelasdb.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {

    @GetMapping("/admin/gerenciar")
    @PreAuthorize("hasRole('admin')")
    public String gerenciarPosts() {
        // lógica para o admin gerenciar posts
        return "adminGerenciamento";
    }
}
