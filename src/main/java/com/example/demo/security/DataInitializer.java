package com.example.demo.security;

import com.example.demo.entity.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initDatabase(UsuarioRepository repository, PasswordEncoder passwordEncoder) {
        return args -> {
            // Verificamos si el usuario 'admin' no existe en la base de datos
            if (repository.findByUsername("admin").isEmpty()) {
                Usuario admin = new Usuario();
                admin.setUsername("admin");
                
                // ¡Aquí ocurre la magia! Encriptamos el "12345" antes de guardarlo en PostgreSQL
                admin.setPassword(passwordEncoder.encode("12345"));
                admin.setRol("ADMIN");
                
                repository.save(admin);
                System.out.println("Usuario administrador creado correctamente en PostgreSQL.");
            }
        };
    }
}
