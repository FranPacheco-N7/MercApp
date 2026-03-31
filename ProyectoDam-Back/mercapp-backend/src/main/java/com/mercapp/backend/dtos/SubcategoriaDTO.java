package com.mercapp.backend.dtos;

import com.mercapp.backend.entities.Subcategoria;

public class SubcategoriaDTO {
    private Long id_subcategoria;
    private String nombre;
    private String imagenPath;

    public SubcategoriaDTO() {}

    public SubcategoriaDTO(Subcategoria subcategoria) {
        this.id_subcategoria = subcategoria.getId();
        this.nombre = subcategoria.getNombre();
        this.imagenPath = subcategoria.getImagenPath();
    }

    // Getters y setters
    public Long getId_subcategoria() {
        return id_subcategoria;
    }

    public void setId_subcategoria(Long id_subcategoria) {
        this.id_subcategoria = id_subcategoria;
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
}
