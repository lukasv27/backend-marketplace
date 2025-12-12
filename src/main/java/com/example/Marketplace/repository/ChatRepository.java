package com.example.Marketplace.repository;

import com.example.Marketplace.model.Chat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ChatRepository extends JpaRepository<Chat, Long> {
    Optional<Chat> findByProducto_IdAndInteresado_Id(Long productoId, Long interesadoId);
}