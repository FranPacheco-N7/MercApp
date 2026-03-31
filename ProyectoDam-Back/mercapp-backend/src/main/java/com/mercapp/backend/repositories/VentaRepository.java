package com.mercapp.backend.repositories;

import com.mercapp.backend.entities.Venta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VentaRepository extends JpaRepository<Venta, Long> {

    List<Venta> findByCompradorId(Long compradorId);

    List<Venta> findByVendedorId(Long vendedorId);
}
