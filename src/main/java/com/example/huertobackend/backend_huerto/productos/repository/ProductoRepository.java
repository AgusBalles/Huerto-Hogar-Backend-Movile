package com.example.huertobackend.backend_huerto.productos.repository;

import com.example.huertobackend.backend_huerto.productos.modelo.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    // Métodos personalizados opcionales
    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    List<Producto> findByStockGreaterThan(Integer stock);

    List<Producto> findByPrecioBetween(Integer precioMin, Integer precioMax);
}