package com.mercapp.backend.controllers;

import com.mercapp.backend.entities.Chat;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.mercapp.backend.services.ChatService;

import java.util.List;

@RestController
@RequestMapping("/api/chats")
@CrossOrigin
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping("/usuario/{usuarioId}")
    public List<Chat> listarChatsPorUsuario(@PathVariable Long usuarioId) {
        return chatService.listarChatsPorUsuario(usuarioId);
    }

    @PostMapping
    public Chat crearChat(@RequestBody Chat chat) {
        return chatService.guardarChat(chat);
    }
}