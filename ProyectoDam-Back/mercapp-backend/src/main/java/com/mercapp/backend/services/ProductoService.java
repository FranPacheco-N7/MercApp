package com.mercapp.backend.services;

import com.mercapp.backend.dtos.ProductoDTO;
import com.mercapp.backend.dtos.ProductoDestacadoDTO;
import com.mercapp.backend.dtos.SubcategoriaDTO;
import com.mercapp.backend.dtos.UsuarioDTO;
import com.mercapp.backend.entities.EstadoProducto;
import com.mercapp.backend.entities.Producto;
import com.mercapp.backend.specifications.ProductoSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Service;
import com.mercapp.backend.repositories.ProductoRepository;

import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    public List<ProductoDTO> listarProductosUsuario(long usuarioId) {

        List<Producto> productos = productoRepository.findByUsuarioId(usuarioId);

        return productos.stream()
                .map(ProductoDTO::new)
                .collect(Collectors.toList());
    }

    public List<ProductoDTO> buscarProductos(
            String texto, Double min, Double max, Long categoriaId, Long subCategoriaId, String orden
    ) {

        Sort sort = Sort.unsorted();

        if (orden != null) {
            if (orden.equalsIgnoreCase("asc")) {
                sort = Sort.by("precio").ascending();
            } else if (orden.equalsIgnoreCase("desc")) {
                sort = Sort.by("precio").descending();
            }
        }

        // 1️⃣ findAll devuelve List<Producto>
        List<Producto> productos = productoRepository.findAll(
                ProductoSpecification.filtro(texto, min, max, categoriaId, subCategoriaId), sort
        );


        // 2️⃣ Convertimos a DTO
        return productos.stream()
                .map(ProductoDTO::new)
                .collect(Collectors.toList());

    }

    public List<ProductoDTO> listarProductosDTO() {
        return productoRepository.findAll().stream()
                .map(ProductoDTO::new)
                .collect(Collectors.toList());
    }

    public long cantidadProductosUsuario(long usuarioId) {
        return productoRepository.countByUsuarioId(usuarioId);
    }

    //Metodo productos destacados
    public List<ProductoDestacadoDTO> getProductosDestacados(Long categoriaId, Long subcategoriaId, List<Long> topUsuarioIds) {

        List<Producto> productosDestacados;

        if (subcategoriaId == null) {

            productosDestacados = productoRepository.findProductosDestacadosCategoria(categoriaId, topUsuarioIds);

        } else {

            productosDestacados = productoRepository.findProductosDestacadosSubcategoria(subcategoriaId, topUsuarioIds);
        }

        return productosDestacados.stream()
                .map(ProductoDestacadoDTO::new)
                .collect(Collectors.toList());
    }

    public ProductoDTO obtenerPorId(Long id) {
        return productoRepository.findById(id)
                .map(ProductoDTO::new)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado con id " + id));
    }

    //Metodo para obtener 5 últimos productos de una subcategoria

    public List<ProductoDTO> getUltimosProductosSubcategoria(Long id) {

        Pageable ultimos5 = PageRequest.of(0, 5);
        List<Producto> producto = productoRepository.findByCategoriaId(id, ultimos5);

        return producto.stream()
                .map(ProductoDTO::new)
                .collect(Collectors.toList());

    }

    //Metodo para obtener 5 últimos productos de un usuario por ID

    public List<ProductoDTO> getUltimosProductosUsuario(Long id) {

        Pageable ultimos5 = PageRequest.of(0, 5);
        List<Producto> producto = productoRepository.findUltimosProductosUsuario(id, ultimos5);

        return producto.stream()
                .map(ProductoDTO::new)
                .collect(Collectors.toList());

    }

    public List<ProductoDTO> getUltimosProductosDependiendo(Long categoriaId, Long subcategoriaId) {

        Pageable ultimos5 = PageRequest.of(0, 5);
        List<Producto> productosDestacados;

        if (subcategoriaId == null) {

            productosDestacados = productoRepository.findUltimosProductosCategoria(categoriaId, ultimos5);

        } else {

            productosDestacados = productoRepository.findUltimosProductosSubCategoria(subcategoriaId, ultimos5);
        }

        return productosDestacados.stream()
                .map(ProductoDTO::new)
                .collect(Collectors.toList());
    }


    public Producto guardarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    public List<Producto> productosPorEstado(EstadoProducto estado) {
        return productoRepository.findByEstado(estado);
    }

    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }


}
