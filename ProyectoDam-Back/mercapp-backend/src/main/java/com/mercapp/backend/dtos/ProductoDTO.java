package com.mercapp.backend.dtos;

import com.mercapp.backend.entities.Categoria;
import com.mercapp.backend.entities.EstadoProducto;
import com.mercapp.backend.entities.Producto;

import java.time.LocalDateTime;

public class ProductoDTO {
    private Long id;
    private String nombre;
    private String descripcion;
    private Double precio;
    private EstadoProducto estado;
    private Boolean comprado;
    private String imagenUrl;
    private Integer stock;
    private LocalDateTime fechaPublicacion;

    private Long categoriaId;
    private Long subcategoriaId;
    private Long usuarioId;


    public ProductoDTO() {}

    public ProductoDTO(Producto producto) {
        this.id = producto.getId();
        this.nombre = producto.getNombre();
        this.descripcion = producto.getDescripcion();
        this.precio = producto.getPrecio();
        this.estado = producto.getEstado();
        this.comprado = producto.getComprado();
        this.imagenUrl = producto.getImagenUrl();
        this.stock = producto.getStock();
        this.fechaPublicacion = producto.getFechaPublicacion();
        this.categoriaId = producto.getCategoria() != null ? producto.getCategoria().getId() : null;
        this.subcategoriaId = producto.getSubcategoria() != null ? producto.getSubcategoria().getId() : null;
        this.usuarioId = producto.getUsuario() != null ? producto.getUsuario().getId() : null;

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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public EstadoProducto getEstado() {
        return estado;
    }

    public void setEstado(EstadoProducto estado) {
        this.estado = estado;
    }

    public Boolean getComprado() {
        return comprado;
    }

    public void setComprado(Boolean comprado) {
        this.comprado = comprado;
    }

    public String getImagenUrl() {
        return imagenUrl;
    }

    public void setImagenUrl(String imagenUrl) {
        this.imagenUrl = imagenUrl;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public LocalDateTime getFechaPublicacion() {
        return fechaPublicacion;
    }

    public void setFechaPublicacion(LocalDateTime fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(Long categoriaId) {
        this.categoriaId = categoriaId;
    }

    public Long getSubcategoriaId() {
        return subcategoriaId;
    }

    public void setSubcategoriaId(Long subcategoriaId) {
        this.subcategoriaId = subcategoriaId;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }
}