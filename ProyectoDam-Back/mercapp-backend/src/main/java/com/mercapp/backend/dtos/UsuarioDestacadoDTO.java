package com.mercapp.backend.dtos;

import com.mercapp.backend.entities.Usuario;

public class UsuarioDestacadoDTO {
    private Long id;
    private String nick;
    private String nombre;
    private String fotoUrl;
    private String localidad;
    private Double valoracionMedia;

    public UsuarioDestacadoDTO(Usuario u) {
        this.id = u.getId();
        this.nick = u.getNick();
        this.nombre = u.getNombre();
        this.fotoUrl = u.getFotoUrl();
        this.localidad = u.getLocalidad();
        this.valoracionMedia = u.getValoracionMedia();
    }


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNick() {
        return nick;
    }

    public void setNick(String nick) {
        this.nick = nick;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFotoUrl() {
        return fotoUrl;
    }

    public void setFotoUrl(String fotoUrl) {
        this.fotoUrl = fotoUrl;
    }

    public String getLocalidad() {
        return localidad;
    }

    public void setLocalidad(String localidad) {
        this.localidad = localidad;
    }

    public Double getValoracionMedia() {
        return valoracionMedia;
    }

    public void setValoracionMedia(Double valoracionMedia) {
        this.valoracionMedia = valoracionMedia;
    }
}