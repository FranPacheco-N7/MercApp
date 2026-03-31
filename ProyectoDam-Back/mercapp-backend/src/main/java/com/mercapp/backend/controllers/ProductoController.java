package com.mercapp.backend.controllers;


import com.mercapp.backend.dtos.CategoriaDTO;
import com.mercapp.backend.dtos.ProductoDTO;
import com.mercapp.backend.entities.Producto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;
import com.mercapp.backend.services.ProductoService;

import java.util.List;


@RestController
@RequestMapping("/api/productos")
@CrossOrigin
public class ProductoController {

    @Autowired
    private ProductoService productoService;


    // Listar Productos usando DTO
    @GetMapping
    public List<ProductoDTO> listarProductos() {

        List<ProductoDTO> productos = productoService.listarProductosDTO();
        return productos;
    }

    //SEGUIR POR AQUI PARA VER SI FUNCIONA
    @GetMapping("/productos/{idUsuario}")
    public List<ProductoDTO> listarProductos(@PathVariable Long idUsuario) {

        List<ProductoDTO> productos = productoService.listarProductosUsuario(idUsuario);
        return productos;

    }


    @GetMapping("/busqueda")
    public List<ProductoDTO> buscar(
            @RequestParam(required = false) String texto,
            @RequestParam(required = false) Double min,
            @RequestParam(required = false) Double max,
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) Long subCategoriaId,
            @RequestParam(required = false) String orden
    ) {
        return productoService.buscarProductos(texto, min, max, categoriaId, subCategoriaId, orden);
    }

    @GetMapping("/cantidad/{id}")
    public long obtenerCantidad(@PathVariable Long id) {

        return productoService.cantidadProductosUsuario(id);
    }
    @GetMapping("/{id}")
    public ProductoDTO obtenerProducto(@PathVariable Long id) {

        return productoService.obtenerPorId(id);
    }

    //Ultimos productos de un usuario
    @GetMapping("/ultimos/{id}")
    public List<ProductoDTO> obtenerUltimosProductos(@PathVariable Long id) {
        return productoService.getUltimosProductosUsuario(id);
    }

    //Ultimos productos categoria
    @GetMapping("/ultimos")
    public List<ProductoDTO> obtenerUltimosProductosDependiendo(@RequestParam(required = false) Long categoriaId,
                                                                @RequestParam(required = false) Long subcategoriaId) {
        return productoService.getUltimosProductosDependiendo(categoriaId, subcategoriaId);
    }

    //Ultimos productos categoria
    @GetMapping("/ultimos/categoria/{id}")
    public List<ProductoDTO> obtenerUltimosProductosCategoria(@PathVariable Long id) {
        return productoService.getUltimosProductosSubcategoria(id);
    }

    //Ultimos productos subcategoria
    @GetMapping("/ultimos/subcategoria/{id}")
    public List<ProductoDTO> obtenerUltimosProductosSubcategoria(@PathVariable Long id) {
        return productoService.getUltimosProductosSubcategoria(id);
    }

    @PostMapping
    public Producto crearProducto(
            @RequestBody Producto producto) {

        return productoService.guardarProducto(producto);
    }

    @DeleteMapping("/{id}")
    public void eliminarProducto(@PathVariable Long id) {
        productoService.eliminarProducto(id);
    }
}