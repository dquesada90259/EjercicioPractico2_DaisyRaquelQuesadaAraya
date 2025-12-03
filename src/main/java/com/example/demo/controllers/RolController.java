package com.example.demo.controllers;

import com.example.demo.domain.Rol;
import com.example.demo.service.RolService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/roles")
public class RolController {

    private final RolService rolService;

    public RolController(RolService rolService) {
        this.rolService = rolService;
    }

    // Listar roles
    @GetMapping
    public String listarRoles(Model model) {
        List<Rol> roles = rolService.listarRoles();
        model.addAttribute("roles", roles);
        return "roles/lista";
    }

    // Formulario crear rol
    @GetMapping("/crear")
    public String crearRolForm(Model model) {
        model.addAttribute("rol", new Rol());
        return "roles/crear";
    }

    // Guardar rol
    @PostMapping("/guardar")
    public String guardarRol(@ModelAttribute Rol rol) {
        rolService.guardarRol(rol);
        return "redirect:/roles";
    }

    // Editar rol
    @GetMapping("/editar/{id}")
    public String editarRolForm(@PathVariable Long id, Model model) {
        Rol rol = rolService.obtenerRolPorId(id);
        model.addAttribute("rol", rol);
        return "roles/editar";
    }

    // Eliminar rol
    @GetMapping("/eliminar/{id}")
    public String eliminarRol(@PathVariable Long id) {
        rolService.eliminarRol(id);
        return "redirect:/roles";
    }
}
