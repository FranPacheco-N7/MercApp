package com.mercapp.backend.controllers;

import com.mercapp.backend.dtos.ResenaDTO;
import com.mercapp.backend.entities.Resena;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.mercapp.backend.services.ResenaService;

import java.util.List;

@RestController
@RequestMapping("/api/resenas")
@CrossOrigin
public class ResenaController {

    @Autowired
    private ResenaService resenaService;

    @GetMapping("/producto/{productoId}")
    public List<Resena> listarResenasPorProducto(@PathVariable Long productoId) {
        return resenaService.listarResenasPorProducto(productoId);
    }

    @GetMapping("/ultimas")
    public List <ResenaDTO> listarUltimas5General() {

        return resenaService.ultimasResenas();
    }

    @GetMapping("/usuario/{usuarioId}/ultimas5")
    public List <ResenaDTO> listarUltimas5Resenas(@PathVariable Long usuarioId) {

        return resenaService.ultimasResenasUsuario(usuarioId);
    }

    @GetMapping("/usuario/{usuarioId}/resenas-recibidas/ultimas5")
    public List <ResenaDTO> listarUltimas5Recibidas(@PathVariable Long usuarioId) {

        return resenaService.ultimasResenasRecibidas(usuarioId);
    }


    @PostMapping
    public Resena crearResena(@RequestBody Resena resena) {
        return resenaService.guardarResena(resena);
    }
}
