package com.mercapp.backend.repositories;

import com.mercapp.backend.entities.Categoria;
import com.mercapp.backend.entities.Subcategoria;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SubcategoriaRepository extends JpaRepository<Subcategoria, Long> {


    Optional<Subcategoria> findByNombre(String nombre);
}
