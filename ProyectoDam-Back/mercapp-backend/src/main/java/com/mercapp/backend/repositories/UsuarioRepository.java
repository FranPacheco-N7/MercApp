package com.mercapp.backend.repositories;

import com.mercapp.backend.entities.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


import org.springframework.data.domain.Pageable;
import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {


    //Metodo para perfiles destacados por categoria
    @Query("""
    SELECT u 
    FROM Usuario u 
    WHERE u.id IN (
        SELECT DISTINCT p.usuario.id 
        FROM Producto p 
        WHERE p.categoria.id = :categoriaId
    )
    ORDER BY u.valoracionMedia DESC
""")
    List<Usuario> findTop5UsuariosPorCategoria(@Param("categoriaId") Long subcategoriaId, Pageable pageable);

    //Metodo para perfiles destacados por subcategoria
    @Query("""
    SELECT u 
    FROM Usuario u 
    WHERE u.id IN (
        SELECT DISTINCT p.usuario.id 
        FROM Producto p 
        WHERE p.subcategoria.id = :subcategoriaId
    )
    ORDER BY u.valoracionMedia DESC
""")
    List<Usuario> findTop5UsuariosPorSubCategoria(@Param("subcategoriaId") Long subcategoriaId, Pageable pageable);



    List<Usuario> findByEmail(String email);



}
