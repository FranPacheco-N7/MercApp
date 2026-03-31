package com.mercapp.backend.services;

import com.mercapp.backend.dtos.SubcategoriaDTO;
import com.mercapp.backend.entities.Categoria;
import com.mercapp.backend.entities.Subcategoria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mercapp.backend.repositories.SubcategoriaRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubcategoriaService {

    @Autowired
    private SubcategoriaRepository subcategoriaRepository;

    public List<Subcategoria> listarSubcategorias() {
        return subcategoriaRepository.findAll();
    }

    public List<SubcategoriaDTO> listarSubcategoriasDTO() {
        return subcategoriaRepository.findAll().stream()
                .map(SubcategoriaDTO::new)
                .collect(Collectors.toList());
    }

    public Subcategoria findByNombre(String nombre) {
        return subcategoriaRepository.findByNombre(nombre)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada: " + nombre));
    }

    public Subcategoria guardarSubcategoria(Subcategoria subcategoria) {
        return subcategoriaRepository.save(subcategoria);
    }
}