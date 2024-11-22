package com.example.freelasdb.freelasdb.controller;


import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/user/home")
    public ResponseEntity<String> userHome() {
        System.out.println("[DEBUG] Acessando userHome com sucesso");
        return ResponseEntity.ok("userHome");
    }
}
