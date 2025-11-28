package com.example.huertobackend.backend_huerto.usuarios.service;

import com.example.huertobackend.backend_huerto.usuarios.modelo.Usuarios;
import com.example.huertobackend.backend_huerto.usuarios.repository.UsuariosRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuariosService {

    private final UsuariosRepository usuariosRepository;

    // Obtener todos los usuarios
    public List<Usuarios> obtenerTodos() {
        return usuariosRepository.findAll();
    }

    // Obtener usuario por ID
    public Optional<Usuarios> obtenerPorId(Long id) {
        return usuariosRepository.findById(id);
    }

    // Obtener usuario por email
    public Optional<Usuarios> obtenerPorEmail(String email) {
        return usuariosRepository.findByEmail(email);
    }

    // Crear nuevo usuario
    public Usuarios guardar(Usuarios usuario) {
        // Verificar si el email ya existe
        if (usuariosRepository.existsByEmail(usuario.getEmail())) {
            throw new RuntimeException("El email ya está registrado: " + usuario.getEmail());
        }
        return usuariosRepository.save(usuario);
    }

    // Actualizar usuario existente
    public Usuarios actualizar(Long id, Usuarios usuarioActualizado) {
        return usuariosRepository.findById(id)
                .map(usuario -> {
                    // Verificar si el nuevo email ya existe (y no es el mismo)
                    if (!usuario.getEmail().equals(usuarioActualizado.getEmail())
                            && usuariosRepository.existsByEmail(usuarioActualizado.getEmail())) {
                        throw new RuntimeException("El email ya está registrado: " + usuarioActualizado.getEmail());
                    }

                    usuario.setEmail(usuarioActualizado.getEmail());
                    usuario.setName(usuarioActualizado.getName());
                    usuario.setPassword(usuarioActualizado.getPassword());
                    return usuariosRepository.save(usuario);
                })
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + id));
    }

    // Eliminar usuario
    public void eliminar(Long id) {
        if (!usuariosRepository.existsById(id)) {
            throw new RuntimeException("Usuario no encontrado con id: " + id);
        }
        usuariosRepository.deleteById(id);
    }

    // Buscar por nombre
    public List<Usuarios> buscarPorNombre(String name) {
        return usuariosRepository.findByNameContainingIgnoreCase(name);
    }

    // Verificar si existe email
    public boolean existeEmail(String email) {
        return usuariosRepository.existsByEmail(email);
    }
}