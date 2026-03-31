package com.mercapp.backend.services;

import com.mercapp.backend.dtos.ProductoDTO;
import com.mercapp.backend.dtos.UsuarioDTO;
import com.mercapp.backend.dtos.UsuarioDestacadoDTO;
import com.mercapp.backend.entities.Usuario;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.mercapp.backend.repositories.UsuarioRepository;
import com.mercapp.backend.repositories.ProductoRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    public List<Usuario> listarUsuarios() {
        return usuarioRepository.findAll();
    }

    public List<UsuarioDTO> listarUsuariosDTO() {
        return usuarioRepository.findAll().stream()
                .map(UsuarioDTO::new)
                .collect(Collectors.toList());
    }

    public List<UsuarioDestacadoDTO> getPerfilesDestacados(Long categoriaId, Long subcategoriaId) {

        List<Usuario> topUsuarios;

        Pageable top5 = PageRequest.of(0, 5); // top 5 usuarios

        //Si no se pasa categoriaId, devolver por categoria
        // si hay categoriaId devolver por subcategoria
        if (subcategoriaId == null)  {
            topUsuarios = usuarioRepository.findTop5UsuariosPorCategoria(categoriaId, top5);
        } else {
            topUsuarios = usuarioRepository.findTop5UsuariosPorSubCategoria(subcategoriaId, top5);
        }


        return topUsuarios.stream()
                .map(UsuarioDestacadoDTO::new)
                .collect(Collectors.toList());
    }

    public UsuarioDTO obtenerPorId(Long id) {

        ModelMapper modelMapper = new ModelMapper();
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        Long cantidadProductos = productoRepository.countByUsuarioId(id);



        UsuarioDTO dto = modelMapper.map(usuario, UsuarioDTO.class);
        dto.setCantidadProductos(cantidadProductos);
        return dto;
    }

    public Usuario guardarUsuario(Usuario usuario) {
        // Validaciones de negocio
        if (usuario.getEmail() == null || usuario.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email obligatorio");
        }
        return usuarioRepository.save(usuario);
    }

    public void eliminarUsuario(Long id) {
        usuarioRepository.deleteById(id);
    }
}
