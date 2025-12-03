package com.example.demo.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/redirectByRole")
public String redirectByRole(Authentication auth) {

    if (auth == null) {
        return "redirect:/login";
    }

    var roles = auth.getAuthorities();

    if (roles.stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))) {
        return "redirect:/usuarios/consultas";
    }

    if (roles.stream().anyMatch(a -> a.getAuthority().equals("ROLE_PROFESOR"))) {
        return "redirect:/reportes";
    }

    if (roles.stream().anyMatch(a -> a.getAuthority().equals("ROLE_ESTUDIANTE"))) {
        return "redirect:/perfil";
    }

    return "redirect:/login";
}

    
}
