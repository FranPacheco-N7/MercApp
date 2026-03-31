package com.mercapp.backend.services;

import com.mercapp.backend.dtos.CategoriaDTO;
import com.mercapp.backend.dtos.SubcategoriaDTO;
import com.mercapp.backend.entities.Categoria;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mercapp.backend.repositories.CategoriaRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

/*    ASÍ ES COMO LO TENÍA ANTES.
      Es mejor manejar DTOs
    public List<Categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }
*/
    public List<CategoriaDTO> listarCategoriasDTO() {
        return categoriaRepository.findAll().stream()
                .map(CategoriaDTO::new)
                .collect(Collectors.toList());
    }

    public List<SubcategoriaDTO> listarSubcategoriasDTO(long idCategoria) {

        Categoria categoria = categoriaRepository.findById(idCategoria)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada"));

        return categoria.getSubcategorias().stream()
                .map(SubcategoriaDTO::new)
                .collect(Collectors.toList());
    }

    public Categoria findByNombre(String nombre) {
        return categoriaRepository.findByNombre(nombre)
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada: " + nombre));
    }

    public Categoria guardarCategoria(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }
}
