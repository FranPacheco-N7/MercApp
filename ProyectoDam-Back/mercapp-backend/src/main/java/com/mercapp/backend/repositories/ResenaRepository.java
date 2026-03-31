package com.mercapp.backend.repositories;

import com.mercapp.backend.entities.Resena;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ResenaRepository extends JpaRepository<Resena, Long> {

    List<Resena> findByProductoId(Long productoId);



    List<Resena> findByUsuarioId(Long usuarioId, Pageable pageable);

    List<Resena> findByProductoUsuarioId(Long usuarioId, Pageable pageable);

    List<Resena> findTop5ByOrderByFechaDesc();
}
