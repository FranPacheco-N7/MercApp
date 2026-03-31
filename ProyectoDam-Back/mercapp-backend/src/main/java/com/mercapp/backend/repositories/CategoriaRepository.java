package com.mercapp.backend.repositories;

import com.mercapp.backend.entities.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CategoriaRepository extends JpaRepository <Categoria, Long> {


    // Esto permite buscar por nombre de categoría
    Optional<Categoria> findByNombre(String nombre);
}
