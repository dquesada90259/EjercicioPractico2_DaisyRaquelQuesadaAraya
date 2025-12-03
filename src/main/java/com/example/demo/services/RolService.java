package com.example.demo.service;

import com.example.demo.domain.Rol;
import com.example.demo.repository.RolRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RolService {

    private final RolRepository repo;

    public RolService(RolRepository repo) {
        this.repo = repo;
    }

    public List<Rol> listarRoles() {
        return repo.findAll();
    }

    public Rol guardarRol(Rol rol) {
        return repo.save(rol);
    }

    public Rol obtenerRolPorId(Long id) {
        Optional<Rol> opt = repo.findById(id);
        return opt.orElse(null);
    }

    public void eliminarRol(Long id) {
        repo.deleteById(id);
    }
}
