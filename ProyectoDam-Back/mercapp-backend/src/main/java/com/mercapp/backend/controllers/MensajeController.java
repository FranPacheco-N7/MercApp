package com.mercapp.backend.controllers;

import com.mercapp.backend.entities.Mensaje;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.mercapp.backend.services.MensajeService;

import java.util.List;

@RestController
@RequestMapping("/api/mensajes")
@CrossOrigin
public class MensajeController {

    @Autowired
    private MensajeService mensajeService;

    @GetMapping("/chat/{chatId}")
    public List<Mensaje> listarMensajesPorChat(@PathVariable Long chatId) {
        return mensajeService.listarMensajesPorChat(chatId);
    }

    @PostMapping
    public Mensaje crearMensaje(@RequestBody Mensaje mensaje) {
        return mensajeService.guardarMensaje(mensaje);
    }
}
