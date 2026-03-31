package com.mercapp.backend.services;

import com.mercapp.backend.entities.Chat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mercapp.backend.repositories.ChatRepository;

import java.util.List;

@Service
public class ChatService {

    @Autowired
    private ChatRepository chatRepository;

    public List<Chat> listarChatsPorUsuario(Long usuarioId) {
        return chatRepository.findByUsuario1IdOrUsuario2Id(usuarioId, usuarioId);
    }

    public Chat guardarChat(Chat chat) {
        return chatRepository.save(chat);
    }
}