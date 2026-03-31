package com.mercapp.backend.repositories;

import com.mercapp.backend.entities.Chat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ChatRepository extends JpaRepository<Chat, Long> {

    List<Chat> findByUsuario1IdOrUsuario2Id(Long u1, Long u2);

    Optional<Chat> findByProductoIdAndUsuario1IdAndUsuario2Id(
            Long productoId, Long u1, Long u2
    );
}
