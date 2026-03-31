package com.mercapp.backend.dtos;

import com.mercapp.backend.entities.Permisos;
import com.mercapp.backend.entities.Usuario;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
import java.util.Date;

public class UsuarioDTO {
    private Long id;
    private String nick;
    private String nombre;
    private String apellidos;
    private String email;
    private String fotoUrl;
    private String localidad;
    private String provincia;
    private String movil;
    private Double valoracionMedia;
    private LocalDateTime fechaRegistro;
    private long cantidadProductos;
    private Permisos permisos;

    public UsuarioDTO() {
    }
//Si se van a meter todos los campos igualmente, ¿merece la pena hacer un DTO?
    public UsuarioDTO(Usuario usuario) {
        this.id = usuario.getId();
        this.nick = usuario.getNick();
        this.nombre = usuario.getNombre();
        this.apellidos = usuario.getApellidos();
        this.email = usuario.getEmail();
        this.fotoUrl = usuario.getFotoUrl();
        this.localidad = usuario.getLocalidad();
        this.provincia = usuario.getProvincia();
        this.movil = usuario.getMovil();
        this.valoracionMedia = usuario.getValoracionMedia();
        this.fechaRegistro = usuario.getFechaRegistro();
        this.permisos = usuario.getPermisos();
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

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getMovil() {
        return movil;
    }

    public void setMovil(String movil) {
        this.movil = movil;
    }

    public Double getValoracionMedia() {
        return valoracionMedia;
    }

    public void setValoracionMedia(Double valoracionMedia) {
        this.valoracionMedia = valoracionMedia;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public long getCantidadProductos() {
        return cantidadProductos;
    }

    public void setCantidadProductos(long cantidadProductos) {
        this.cantidadProductos = cantidadProductos;
    }

    public Permisos getPermisos() {
        return permisos;
    }

    public void setPermisos(Permisos permisos) {
        this.permisos = permisos;
    }
}