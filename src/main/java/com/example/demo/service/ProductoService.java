package com.example.demo.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ProductoDTO;
import com.example.demo.entity.Categoria;
import com.example.demo.entity.Producto;
import com.example.demo.repository.CategoriaRepository;
import com.example.demo.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository; // <-- NUEVO

    // Inyectamos ambos repositorios
    public ProductoService(ProductoRepository productoRepository, CategoriaRepository categoriaRepository) {
        this.productoRepository = productoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    // CREATE (Modificado)
    public void guardarProducto(ProductoDTO dto) {
        // 1. Buscamos la categoría en la BD
        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("La categoría ingresada no existe"));

        // 2. Armamos el producto
        Producto p = new Producto();
        p.setNombre(dto.getNombre());
        p.setPrecio(dto.getPrecio());
        p.setCategoria(categoria); // <-- Lo conectamos a la categoría

        productoRepository.save(p);
    }

    /*
     * PARA EL YO DEL FUTURO - PAGINACIÓN:
     * Agregamos los parámetros 'page' (número de página) y 'size' (cantidad de elementos).
     * Nota: En programación, la primera página siempre es la 0, no la 1.
     */
    public Page<ProductoDTO> obtenerProductos(String filtroNombre, int page, int size) {
        
        // 1. Creamos el objeto Pageable. Es como las "instrucciones de corte" para la base de datos.
        Pageable instruccionesDePagina = PageRequest.of(page, size);
        
        // 2. Aquí guardaremos el resultado crudo de la Base de Datos
        Page<Producto> productosPage; 

        // 3. ¿El usuario buscó una palabra?
        if (filtroNombre != null && !filtroNombre.isBlank()) {
            // Buscamos con filtro Y le pasamos las instrucciones de corte
            productosPage = productoRepository.findByNombreContainingIgnoreCase(filtroNombre, instruccionesDePagina);
        } else {
            // Buscamos todos, pero pasándole las instrucciones de corte (findAll ya viene preparado para esto)
            productosPage = productoRepository.findAll(instruccionesDePagina);
        }

        /* 
         * 4. Convertimos la Page<Producto> a Page<ProductoDTO>.
         * A diferencia de las 'List' que necesitaban .stream().map(), los objetos 'Page' 
         * traen la función .map() incorporada de forma nativa. ¡Es más limpio!
         */
        return productosPage.map(p -> {
            ProductoDTO dto = new ProductoDTO();
            dto.setId(p.getId());
            dto.setNombre(p.getNombre());
            dto.setPrecio(p.getPrecio());
            
            if (p.getCategoria() != null) {
                dto.setCategoriaId(p.getCategoria().getId());
                dto.setCategoriaNombre(p.getCategoria().getNombre());
            }
            return dto;
        });
    }

    // UPDATE (Modificado)
    public void actualizarProducto(Long id, ProductoDTO dto) {
        Producto p = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new RuntimeException("La categoría ingresada no existe"));

        p.setNombre(dto.getNombre());
        p.setPrecio(dto.getPrecio());
        p.setCategoria(categoria); // <-- Actualizamos la categoría

        productoRepository.save(p);
    }

    // DELETE (Se queda igual)
    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }
}