package com.mercapp.backend.controllers;

import com.mercapp.backend.dtos.ProductoDTO;
import com.mercapp.backend.dtos.UsuarioDTO;
import com.mercapp.backend.entities.Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.mercapp.backend.services.UsuarioService;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;


    // Listar categorías con subcategorías usando DTO
    @GetMapping
    public List<UsuarioDTO> listarProductos() {

        List<UsuarioDTO> usuarios = usuarioService.listarUsuariosDTO();
        return usuarios;
    }

    @GetMapping("/{id}")
    public UsuarioDTO obtenerUsuario(@PathVariable Long id) {
        return usuarioService.obtenerPorId(id);
    }

    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return usuarioService.guardarUsuario(usuario);
    }

    @DeleteMapping("/{id}")
    public void eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
    }
}
