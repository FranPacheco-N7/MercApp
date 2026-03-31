package com.mercapp.backend.dtos;

import com.mercapp.backend.entities.Resena;

import java.time.LocalDateTime;

public class ResumenResenaDTO {

    private Long id;
    private String comentario;
    private Double puntuacion;
    private LocalDateTime fecha;

    private String usuarioNombre;
    private String productoNombre;

    public ResumenResenaDTO(Resena resena) {
        this.id = resena.getId();
        this.comentario = resena.getComentario();
        this.puntuacion = resena.getPuntuacion();
        this.fecha = resena.getFecha();
        this.usuarioNombre = resena.getUsuario().getNick();
        this.productoNombre = resena.getProducto().getNombre();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Double getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(Double puntuacion) {
        this.puntuacion = puntuacion;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getUsuarioNombre() {
        return usuarioNombre;
    }

    public void setUsuarioNombre(String usuarioNombre) {
        this.usuarioNombre = usuarioNombre;
    }

    public String getProductoNombre() {
        return productoNombre;
    }

    public void setProductoNombre(String productoNombre) {
        this.productoNombre = productoNombre;
    }
}
