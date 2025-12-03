package com.example.demo.controllers;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PerfilController {

    @GetMapping("/perfil")
    public String perfil(Authentication auth, Model model) {
        model.addAttribute("usuario", auth.getName());
        return "perfil/perfil-estudiante";
    }
}