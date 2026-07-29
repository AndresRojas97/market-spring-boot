package com.example.demo.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.demo.dto.MensajeErrorDTO;

@RestControllerAdvice // Le dice a Spring: "Soy el paramédico global de los controladores"
public class GlobalExceptionHandler {

    // 1. Manejar el error cuando un ID no existe (RuntimeException)
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<MensajeErrorDTO> manejarErrorDeEjecucion(RuntimeException ex) {
        MensajeErrorDTO error = new MensajeErrorDTO();
        error.setMensaje(ex.getMessage()); // Captura el texto "Producto no encontrado"
        error.setEstado(HttpStatus.NOT_FOUND.value()); // Devuelve un código 404

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    // 2. Manejar los errores de VALIDACIÓN del Nivel 1 (@Valid)
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> manejarValidaciones(MethodArgumentNotValidException ex) {
        Map<String, String> errores = new HashMap<>();
        
        // Recorre todos los campos que fallaron y guarda el mensaje que pusimos en el DTO
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errores.put(error.getField(), error.getDefaultMessage());
        });

        return new ResponseEntity<>(errores, HttpStatus.BAD_REQUEST); // Devuelve un código 400
    }

    // 3. Manejar el error cuando intentas borrar algo que está en uso (Llaves foráneas)
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<MensajeErrorDTO> manejarViolacionDeIntegridad(DataIntegrityViolationException ex) {
        MensajeErrorDTO error = new MensajeErrorDTO();
        error.setMensaje("No puedes eliminar esta categoría porque tiene productos vinculados.");
        error.setEstado(HttpStatus.CONFLICT.value()); // Devuelve un código 409 (Conflicto)

        return new ResponseEntity<>(error, HttpStatus.CONFLICT);
    }
}