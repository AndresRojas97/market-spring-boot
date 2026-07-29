package com.example.demo.repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.demo.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    // Spring Boot hace magia aquí: creará automáticamente la consulta SQL para buscar por 'username'
    Optional<Usuario> findByUsername(String username);
}
