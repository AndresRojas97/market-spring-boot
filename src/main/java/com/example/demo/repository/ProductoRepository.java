package com.example.demo.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
    
    /* 
     * PARA EL YO DEL FUTURO:
     * 1. Cambiamos 'List' por 'Page'. Esto le dice a Spring que devuelva los datos divididos.
     * 2. Agregamos 'Pageable pageable' al final de los parámetros. Esto es obligatorio 
     *    para que Spring sepa qué número de página queremos y de qué tamaño.
     */
    Page<Producto> findByNombreContainingIgnoreCase(String nombre, Pageable pageable);
    
}

