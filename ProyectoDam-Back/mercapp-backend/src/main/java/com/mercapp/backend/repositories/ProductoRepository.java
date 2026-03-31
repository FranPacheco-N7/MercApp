package com.mercapp.backend.repositories;

import com.mercapp.backend.dtos.ProductoDTO;
import com.mercapp.backend.entities.EstadoProducto;
import com.mercapp.backend.entities.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import org.springframework.data.domain.Pageable;
import java.util.List;

public interface ProductoRepository extends JpaRepository<Producto, Long>, JpaSpecificationExecutor<Producto> {

    List<Producto> findByEstado(EstadoProducto estado);

    List<Producto> findByUsuarioId(Long usuarioId);

    long countByUsuarioId(Long usuarioId);

    List<Producto> findByCategoriaId(Long categoriaId, Pageable pageable);

    List<Producto> findByPrecioBetween(Double min, Double max);




    //Metodo para productos destacados por categoria

    @Query("""
        SELECT p 
        FROM Producto p
        WHERE p.comprado = false
          AND p.usuario.id IN :usuarioIds
          AND p.categoria.id = :categoriaId
    """)
    List<Producto> findProductosDestacadosCategoria(@Param("categoriaId") Long categoriaId,
                                                       @Param("usuarioIds") List<Long> usuarioIds);

    //Metodo para productos destacados por subcategoria

    @Query("""
        SELECT p 
        FROM Producto p
        WHERE p.comprado = false
          AND p.usuario.id IN :usuarioIds
          AND p.subcategoria.id = :subcategoriaId
    """)
    List<Producto> findProductosDestacadosSubcategoria(@Param("subcategoriaId") Long categoriaId,
                                                      @Param("usuarioIds") List<Long> usuarioIds);

    // Ultimos productos añadidos de un usuario
    @Query("""
            SELECT p
            FROM Producto p
            WHERE p.usuario.id = :usuarioId
            ORDER BY p.fechaPublicacion DESC
            """)

    List<Producto> findUltimosProductosUsuario(@Param("usuarioId") Long usuarioId, Pageable pageable);

    // Ultimos productos añadidos en una categoria
    @Query("""
            SELECT p
            FROM Producto p
            WHERE p.categoria.id = :categoriaId
            ORDER BY p.fechaPublicacion DESC
            """)

    List<Producto> findUltimosProductosCategoria(@Param("categoriaId") Long usuarioId, Pageable pageable);

    // Ultimos productos añadidos en una subcategoria
    @Query("""
            SELECT p
            FROM Producto p
            WHERE p.subcategoria.id = :subcategoriaId
            ORDER BY p.fechaPublicacion DESC
            """)

    List<Producto> findUltimosProductosSubCategoria(@Param("subcategoriaId") Long usuarioId, Pageable pageable);
}



