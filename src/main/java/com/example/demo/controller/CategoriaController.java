package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Categoria;
import com.example.demo.repository.CategoriaRepository;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaRepository categoriaRepository;

    public CategoriaController(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @PostMapping
    public void crearCategoria(@RequestBody Categoria categoria) {
        categoriaRepository.save(categoria);
    }

    @GetMapping
    public List<Categoria> obtenerCategorias() {
        return categoriaRepository.findAll();
    }

    //UPDATE
    @PutMapping("/{id}")
    public void actualizarCategoria(@PathVariable Long id, @RequestBody Categoria categoriaActualizada) {
        // 1. Buscamos la categoría en la BD
        Categoria categoriaExistente = categoriaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("La categoría ingresada no existe"));

        // 2. Actualizamos los datos
        categoriaExistente.setNombre(categoriaActualizada.getNombre());

        // 3. Guardamos la categoría actualizada
        categoriaRepository.save(categoriaExistente);
    }

    //DELETE
    @DeleteMapping("/{id}")
    public void eliminarCategoria(@PathVariable Long id) {
        categoriaRepository.deleteById(id);
    }

}