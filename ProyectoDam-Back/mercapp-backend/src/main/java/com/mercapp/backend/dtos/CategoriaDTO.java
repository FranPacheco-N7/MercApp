package com.mercapp.backend.dtos;

import com.mercapp.backend.entities.Categoria;
import com.mercapp.backend.dtos.SubcategoriaDTO;

import java.util.List;
import java.util.stream.Collectors;

public class CategoriaDTO {
    private Long id_categoria;
    private String nombre;
    private String imagenPath;
    private List<SubcategoriaDTO> subcategorias;

    public CategoriaDTO() {}

    public CategoriaDTO(Categoria categoria) {
        this.id_categoria = categoria.getId();
        this.nombre = categoria.getNombre();
        this.imagenPath = categoria.getImagenPath();
        // Convertimos las subcategorías a DTO
        if (categoria.getSubcategorias() != null) {
            this.subcategorias = categoria.getSubcategorias()
                    .stream()
                    .map(SubcategoriaDTO::new)
                    .collect(Collectors.toList());
        }
    }

    // Getters y setters
    public Long getId_categoria() {
        return id_categoria;
    }

    public void setId_categoria(Long id_categoria) {
        this.id_categoria = id_categoria;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getImagenPath() {
        return imagenPath;
    }

    public void setImagenPath(String imagenPath) {
        this.imagenPath = imagenPath;
    }

    public List<SubcategoriaDTO> getSubcategorias() {
        return subcategorias;
    }

    public void setSubcategorias(List<SubcategoriaDTO> subcategorias) {
        this.subcategorias = subcategorias;
    }
}