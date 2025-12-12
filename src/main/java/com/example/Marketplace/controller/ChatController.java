package com.example.Marketplace.controller;

import com.example.Marketplace.model.Chat;
import com.example.Marketplace.model.Mensaje;
import com.example.Marketplace.service.ChatService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/chats")
@CrossOrigin(origins = "*")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    // Obtener el chat de un producto para un interesado específico (crea si no existe)
    @GetMapping("/{productoId}/persona/{interesadoId}")
    public ResponseEntity<Chat> getChat(
            @PathVariable Long productoId,
            @PathVariable Long interesadoId) {
        Chat chat = chatService.getChatByProducto(productoId, interesadoId);
        return ResponseEntity.ok(chat);
    }

    // Obtener mensajes de un chat específico (producto + interesado)
@GetMapping("/{productoId}/persona/{interesadoId}/mensajes")
public ResponseEntity<List<Mensaje>> getMensajes(
        @PathVariable Long productoId,
        @PathVariable Long interesadoId) {
    List<Mensaje> mensajes = chatService.getMensajesParaUsuario(productoId, interesadoId);
    return ResponseEntity.ok(mensajes);
}


    // Enviar mensaje desde un interesado a un chat (producto + interesado)
@PostMapping(
    path = "/{productoId}/persona/{interesadoId}/mensajes",
    consumes = "text/plain"
)
public ResponseEntity<Mensaje> enviarMensaje(
        @PathVariable Long productoId,
        @PathVariable Long interesadoId,
        @RequestBody String contenido) {
    Mensaje mensaje = chatService.enviarMensaje(productoId, interesadoId, contenido);
    return ResponseEntity.ok(mensaje);
}


    // Manejo básico de errores de validación para evitar 500 genérico
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}