package com.mercapp.backend.controllers;

import com.mercapp.backend.dtos.*;
import com.mercapp.backend.entities.Subcategoria;
import com.mercapp.backend.services.ProductoService;
import com.mercapp.backend.services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.mercapp.backend.services.SubcategoriaService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/subcategorias")
@CrossOrigin
public class SubcategoriaController {

    @Autowired
    private SubcategoriaService subcategoriaService;

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private ProductoService productoService;
    @GetMapping
    public List<SubcategoriaDTO> listarSubcategorias() {

        List<SubcategoriaDTO> subCategorias = subcategoriaService.listarSubcategoriasDTO();

        return subCategorias;
    }

   /* @GetMapping("/{nombre}")
    public Map<String, Object> getSubcategoria(@PathVariable String nombre) {

        Subcategoria subcategoria = subcategoriaService.findByNombre(nombre);

        Long categoriaId = subcategoria.getCategoria().getId();

        //CAMBIAR Y USAR PARAMETROS CON CATEGORIAID Y SUBCATEGORID (CREO QUE ESTE METODO NO SE USA EN NINGUN SITIO)
        List<UsuarioDestacadoDTO> perfiles = usuarioService.getPerfilesDestacados(categoriaId);
        List<Long> topUsuarioIds = perfiles.stream().map(UsuarioDestacadoDTO::getId).toList();
        List<ProductoDestacadoDTO> productos = productoService.getProductosDestacados(categoriaId, topUsuarioIds);

        Map<String, Object> response = new HashMap<>();
        response.put("subcategoria", subcategoria.getNombre());
        response.put("perfilesDestacados", perfiles);
        response.put("productosDestacados", productos);

        return response;
    }
*/
    @PostMapping
    public Subcategoria crearSubcategoria(@RequestBody Subcategoria subcategoria) {
        return subcategoriaService.guardarSubcategoria(subcategoria);
    }
}