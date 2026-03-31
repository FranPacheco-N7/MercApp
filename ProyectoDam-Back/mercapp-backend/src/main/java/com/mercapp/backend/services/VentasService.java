package com.mercapp.backend.services;

import com.mercapp.backend.entities.Venta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mercapp.backend.repositories.VentaRepository;

import java.util.List;

@Service
public class VentasService {

    @Autowired
    private VentaRepository ventaRepository;

    public List<Venta> listarVentas() {
        return ventaRepository.findAll();
    }

    public Venta guardarVenta(Venta venta) {
        // Puedes agregar validaciones: cantidad > 0, comprador != vendedor, etc.
        return ventaRepository.save(venta);
    }
}