package com.mercapp.backend.controllers;

import com.mercapp.backend.dtos.*;
import com.mercapp.backend.entities.Categoria;
import com.mercapp.backend.entities.Subcategoria;
import com.mercapp.backend.services.CategoriaService;
import com.mercapp.backend.services.ProductoService;
import com.mercapp.backend.services.SubcategoriaService;
import com.mercapp.backend.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/categorias")
@CrossOrigin
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @Autowired
    private SubcategoriaService subcategoriaService;
    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ProductoService productoService;

    // Listar categorías con subcategorías usando DTO
    @GetMapping
    public List<CategoriaDTO> listarCategorias() {

        List<CategoriaDTO> categorias = categoriaService.listarCategoriasDTO(); //hasta aquí es lo que tenia antes,
                                                        // pero con DTOs se coge esa Lista y se mapea usando CegoriaDTO
        return categorias;
    }


    //ENDPOINT para listar subcategorias
    @GetMapping("/categoria/{idCategoria}")
    public List<SubcategoriaDTO> getSubcategoria(@PathVariable long idCategoria) {

        List<SubcategoriaDTO> subCategorias = categoriaService.listarSubcategoriasDTO(idCategoria);

        return subCategorias;

    }

    //PROBAR MAÑANA QUE FUNCIONA PASANDO UNA ID O LAS DOS EN EL FRONT
    //ENDPOINT para perfiles y productos destacados de una categoria
    @GetMapping("/categoria/destacados")
    public Map<String, Object> getDestacados(
            @RequestParam(required = false) Long categoriaId,
            @RequestParam(required = false) Long subcategoriaId) {

        //Subcategoria subcategoria = subcategoriaService.findByNombre(subcategoriaNombre);

        List<UsuarioDestacadoDTO> perfilesDestacados = usuarioService.getPerfilesDestacados(categoriaId, subcategoriaId);
        List<Long> topUsuarioIds = perfilesDestacados.stream().map(UsuarioDestacadoDTO::getId).toList();
        List<ProductoDestacadoDTO> productosDestacados = productoService.getProductosDestacados(categoriaId, subcategoriaId, topUsuarioIds);

        //Dos arrays independiente dentro de un objeto JSON/String
        Map<String, Object> response = new HashMap<>();
        response.put("perfilesDestacados", perfilesDestacados);
        response.put("productosDestacados", productosDestacados);

        return response;
    }

    // Crear categoría sigue usando la entidad directamente
    @PostMapping
    public Categoria crearCategoria(@RequestBody Categoria categoria) {
        return categoriaService.guardarCategoria(categoria);
    }
}