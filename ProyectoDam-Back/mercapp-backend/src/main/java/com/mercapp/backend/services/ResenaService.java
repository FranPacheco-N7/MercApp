package com.mercapp.backend.services;

import com.mercapp.backend.dtos.ResenaDTO;
import com.mercapp.backend.dtos.ResumenResenaDTO;
import com.mercapp.backend.entities.Resena;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import com.mercapp.backend.repositories.ResenaRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ResenaService {

    @Autowired
    private ResenaRepository resenaRepository;


    public List<Resena> listarResenasPorProducto(Long productoId) {
        return resenaRepository.findByProductoId(productoId);
    }



    public List<ResenaDTO> ultimasResenasUsuario(Long usuarioId) {

        Pageable ultimasCinco = PageRequest.of(0, 5, Sort.by("fecha"));

        List<Resena> resenas = resenaRepository.findByUsuarioId(usuarioId, ultimasCinco);

        return resenas.stream()
                .map(ResenaDTO::new)
                .collect(Collectors.toList());
    }

    public List<ResenaDTO> ultimasResenasRecibidas(Long usuarioId) {
        Pageable ultimasCinco = PageRequest.of(0, 5, Sort.by("fecha"));

        List<Resena> resenas = resenaRepository.findByProductoUsuarioId(usuarioId, ultimasCinco);
        System.out.println("Reseñas encontradas: " + resenas.size());
        return resenas.stream()
                .map(ResenaDTO::new)
                .collect(Collectors.toList());
    }


    public List<ResenaDTO> ultimasResenas() {

        List<Resena> resenas = resenaRepository.findTop5ByOrderByFechaDesc();

        return resenas.stream()
                .map(ResenaDTO::new)
                .collect(Collectors.toList());

    }
    public Resena guardarResena(Resena resena) {
        if (resena.getPuntuacion() < 1 || resena.getPuntuacion() > 5) {
            throw new IllegalArgumentException("Puntuación debe ser entre 1 y 5");
        }
        return resenaRepository.save(resena);
    }
}