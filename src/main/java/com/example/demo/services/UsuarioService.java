package com.example.demo.service;

import com.example.demo.domain.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService {

    private final UsuarioRepository repo;

    public UsuarioService(UsuarioRepository repo) {
        this.repo = repo;
    }
    
    public List<Usuario> usuariosPorRangoFecha(LocalDate inicio, LocalDate fin) {
    return repo.findByFechaCreacionBetween(inicio, fin);
    }

    // Listar todos los usuarios
    public List<Usuario> listarUsuarios() {
        return repo.findAll();
    }

    // Guardar o actualizar usuario
    public Usuario guardarUsuario(Usuario usuario) {
        return repo.save(usuario);
    }

    // Obtener usuario por ID
    public Usuario obtenerUsuarioPorId(Long id) {
        Optional<Usuario> opt = repo.findById(id);
        return opt.orElse(null);
    }

    // Eliminar usuario por ID
    public void eliminarUsuario(Long id) {
        repo.deleteById(id);
    }

    // Buscar usuarios por rol
    public List<Usuario> usuariosPorRol(String rol) {
        return repo.findByRolNombre(rol);
    }

    // Buscar usuarios por texto que coincida en email o nombre
    public List<Usuario> usuariosPorNombreOEmail(String texto) {
        return repo.findByEmailContainingOrNombreContaining(texto, texto);
    }

    // Contar usuarios activos
    public long contarActivos() {
        return repo.countByActivo(true);
    }

    // Contar usuarios inactivos
    public long contarInactivos() {
        return repo.countByActivo(false);
    }

    // Listar usuarios ordenados por fecha de creación ascendente
    public List<Usuario> usuariosOrdenadosPorFecha() {
        return repo.findAllByOrderByFechaCreacionAsc();
    }
}
