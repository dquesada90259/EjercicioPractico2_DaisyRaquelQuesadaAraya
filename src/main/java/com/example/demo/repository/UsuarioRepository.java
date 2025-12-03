package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDate;
import com.example.demo.domain.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    Usuario findByEmail(String email); 

    List<Usuario> findByRolNombre(String rol);

    List<Usuario> findByFechaCreacionBetween(LocalDate inicio, LocalDate fin);

    List<Usuario> findByEmailContainingOrNombreContaining(String email, String nombre);

    long countByActivo(boolean activo);

    List<Usuario> findAllByOrderByFechaCreacionAsc();
}