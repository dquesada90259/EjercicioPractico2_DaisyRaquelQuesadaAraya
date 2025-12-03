package com.example.demo.security;

import com.example.demo.domain.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UsuarioRepository repo;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

    Usuario u = repo.findByEmail(email);
    if (u == null) {
        System.out.println("Usuario no encontrado: " + email);
        throw new UsernameNotFoundException("Usuario no encontrado");
    }

    System.out.println("Usuario encontrado: " + u.getEmail() + " - Password: " + u.getPassword());

    return User.builder()
            .username(u.getEmail())
            .password(u.getPassword()) 
            .roles(u.getRol().getNombre().toUpperCase())
            .disabled(!u.isActivo())
            .build();
}
}