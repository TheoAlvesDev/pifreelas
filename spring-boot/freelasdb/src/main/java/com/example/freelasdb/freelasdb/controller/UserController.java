package com.example.freelasdb.freelasdb.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserController {

    @GetMapping("/user/home")
    @PreAuthorize("hasAnyRole('user', 'admin')")
    public String userHome() {
        return "userHome";
    }
}
