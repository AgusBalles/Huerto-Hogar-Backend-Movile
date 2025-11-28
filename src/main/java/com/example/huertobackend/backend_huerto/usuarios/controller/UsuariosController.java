package com.example.huertobackend.backend_huerto.usuarios.controller;

import com.example.huertobackend.backend_huerto.usuarios.modelo.Usuarios;
import com.example.huertobackend.backend_huerto.usuarios.service.UsuariosService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UsuariosController {

    private final UsuariosService usuariosService;

    // GET - Obtener todos los usuarios
    @GetMapping
    public ResponseEntity<List<Usuarios>> obtenerTodos() {
        return ResponseEntity.ok(usuariosService.obtenerTodos());
    }

    // GET - Obtener usuario por ID
    @GetMapping("/{id}")
    public ResponseEntity<Usuarios> obtenerPorId(@PathVariable Long id) {
        return usuariosService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GET - Obtener usuario por email
    @GetMapping("/email/{email}")
    public ResponseEntity<Usuarios> obtenerPorEmail(@PathVariable String email) {
        return usuariosService.obtenerPorEmail(email)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST - Crear nuevo usuario
    @PostMapping
    public ResponseEntity<?> crear(@RequestBody Usuarios usuario) {
        try {
            Usuarios nuevoUsuario = usuariosService.guardar(usuario);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoUsuario);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }

    // PUT - Actualizar usuario existente
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @RequestBody Usuarios usuario) {
        try {
            Usuarios usuarioActualizado = usuariosService.actualizar(id, usuario);
            return ResponseEntity.ok(usuarioActualizado);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // DELETE - Eliminar usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        try {
            usuariosService.eliminar(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // GET - Buscar por nombre
    @GetMapping("/buscar")
    public ResponseEntity<List<Usuarios>> buscarPorNombre(@RequestParam String name) {
        return ResponseEntity.ok(usuariosService.buscarPorNombre(name));
    }

    // GET - Verificar si existe email
    @GetMapping("/existe/{email}")
    public ResponseEntity<Boolean> existeEmail(@PathVariable String email) {
        return ResponseEntity.ok(usuariosService.existeEmail(email));
    }
}