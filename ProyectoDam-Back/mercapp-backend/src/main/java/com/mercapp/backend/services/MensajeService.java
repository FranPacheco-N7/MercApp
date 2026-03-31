package com.mercapp.backend.services;

import com.mercapp.backend.entities.Mensaje;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mercapp.backend.repositories.MensajeRepository;

import java.util.List;

@Service
public class MensajeService {

    @Autowired
    private MensajeRepository mensajeRepository;

    public List<Mensaje> listarMensajesPorChat(Long chatId) {
        return mensajeRepository.findByChatIdOrderByFechaAsc(chatId);
    }

    public Mensaje guardarMensaje(Mensaje mensaje) {
        return mensajeRepository.save(mensaje);
    }
}