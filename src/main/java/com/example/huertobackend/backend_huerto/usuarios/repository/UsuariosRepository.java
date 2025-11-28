package com.example.huertobackend.backend_huerto.usuarios.repository;

import com.example.huertobackend.backend_huerto.usuarios.modelo.Usuarios;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UsuariosRepository extends JpaRepository<Usuarios, Long> {

    // Buscar por email (único)
    Optional<Usuarios> findByEmail(String email);

    // Verificar si existe por email
    boolean existsByEmail(String email);

    // Buscar por nombre (contiene)
    List<Usuarios> findByNameContainingIgnoreCase(String name);
}
