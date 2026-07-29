package com.example.demo.controller;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ProductoDTO;
import com.example.demo.service.ProductoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    /*
     * PARA EL YO DEL FUTURO:
     * Usamos 'defaultValue'. Si el cliente entra a la página y no pide un número de página
     * específico, Spring asumirá automáticamente que quiere la página 0 y de tamaño 5.
     * Así evitamos que la aplicación falle si falta el parámetro.
     */
    @GetMapping
    public Page<ProductoDTO> obtenerProductos(
            @RequestParam(required = false) String buscar,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {
        
        return productoService.obtenerProductos(buscar, page, size);
    }
    
    @PostMapping
    public void crearProducto(@RequestBody @Valid ProductoDTO dto) {
        productoService.guardarProducto(dto);
    }

    @PutMapping("/{id}")
    public void actualizar(@PathVariable Long id, @Valid @RequestBody ProductoDTO dto) {
        productoService.actualizarProducto(id, dto);
    }

    @DeleteMapping("/{id}")
    public void borrarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
    }
}