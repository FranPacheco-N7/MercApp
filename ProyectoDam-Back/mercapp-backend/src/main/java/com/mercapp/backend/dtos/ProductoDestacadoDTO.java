package com.mercapp.backend.dtos;

import com.mercapp.backend.entities.EstadoProducto;
import com.mercapp.backend.entities.Producto;

public class ProductoDestacadoDTO {
    private Long id;
    private String nombre;
    private Double precio;
    private String imagenUrl;
    private EstadoProducto estado;
    private Long usuarioId;

    public ProductoDestacadoDTO(Producto p) {
        this.id = p.getId();
        this.nombre = p.getNombre();
        this.precio = p.getPrecio();
        this.imagenUrl = p.getImagenUrl();
        this.estado = p.getEstado();
        this.usuarioId = p.getUsuario().getId();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public EstadoProducto getEstado() {
        return estado;
    }

    public void setEstado(EstadoProducto estado) {
        this.estado = estado;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
}