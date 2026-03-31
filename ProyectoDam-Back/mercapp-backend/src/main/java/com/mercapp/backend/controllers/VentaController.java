package com.mercapp.backend.controllers;

import com.mercapp.backend.entities.Venta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.mercapp.backend.services.VentasService;

import java.util.List;

@RestController
@RequestMapping("/api/ventas")
@CrossOrigin
public class VentaController {

    @Autowired
    private VentasService ventaService;

    @GetMapping
    public List<Venta> listarVentas() {
        return ventaService.listarVentas();
    }

    @PostMapping
    public Venta crearVenta(@RequestBody Venta venta) {
        return ventaService.guardarVenta(venta);
    }
}