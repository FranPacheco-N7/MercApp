package com.mercapp.backend.dtos;

import com.mercapp.backend.entities.Resena;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

public class ResenaDTO {


    private Long idResena;
    private Long productoId;
    private String imagenProducto;
    private Long usuarioId;
    private String usuarioNick;
    private Double puntuacion;
    private String comentario;
    private LocalDateTime fecha;

    public ResenaDTO() {};

    public ResenaDTO(Resena resena) {

        this.idResena = resena.getId();
        this.productoId = resena.getProducto().getId();
        this.imagenProducto = resena.getProducto().getImagenUrl();
        this.usuarioId = resena.getUsuario().getId();
        this.usuarioNick = resena.getUsuario().getNick();
        this.puntuacion = resena.getPuntuacion();
        this.comentario = resena.getComentario();
        this.fecha = resena.getFecha();
    }

    public Long getIdResena() {
        return idResena;
    }

    public void setIdResena(Long idResena) {
        this.idResena = idResena;
    }

    public Long getProductoId() {
        return productoId;
    }

    public void setProductoId(Long productoId) {
        this.productoId = productoId;
    }

    public String getImagenProducto() {
        return imagenProducto;
    }

    public void setImagenProducto(String imagenProducto) {
        this.imagenProducto = imagenProducto;
    }

    public String getUsuarioNick() {
        return usuarioNick;
    }

    public void setUsuarioNick(String usuarioNick) {
        this.usuarioNick = usuarioNick;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Double getPuntuacion() {
        return puntuacion;
    }

    public void setPuntuacion(Double puntuacion) {
        this.puntuacion = puntuacion;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
}

