package com.example.demo.controllers;

import com.example.demo.domain.Usuario;
import com.example.demo.service.UsuarioService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.time.LocalDate;

@Controller
public class UsuarioConsultaController {

    private final UsuarioService usuarioService;

    public UsuarioConsultaController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/usuarios/consultas")
    public String consultasUsuarios(Model model) {

        model.addAttribute("usuariosPorRol", usuarioService.usuariosPorRol("ESTUDIANTE"));
        model.addAttribute("usuariosPorFecha", usuarioService.usuariosPorRangoFecha(
                LocalDate.now().minusDays(30),
                LocalDate.now()
        ));
        model.addAttribute("usuariosPorNombreEmail", usuarioService.usuariosPorNombreOEmail("ana"));
        model.addAttribute("totalActivos", usuarioService.contarActivos());
        model.addAttribute("totalInactivos", usuarioService.contarInactivos());
        model.addAttribute("usuariosOrdenados", usuarioService.usuariosOrdenadosPorFecha());

        return "usuarios/usuarios-consultas";
    }
}