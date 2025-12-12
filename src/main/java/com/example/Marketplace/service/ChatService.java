package com.example.Marketplace.service;

import com.example.Marketplace.model.Chat;
import com.example.Marketplace.model.Mensaje;
import com.example.Marketplace.model.Persona;
import com.example.Marketplace.model.Producto;
import com.example.Marketplace.repository.ChatRepository;
import com.example.Marketplace.repository.MensajeRepository;
import com.example.Marketplace.repository.PersonaRepository;
import com.example.Marketplace.repository.ProductoRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatService {

    private final ChatRepository chatRepository;
    private final MensajeRepository mensajeRepository;
    private final ProductoRepository productoRepository;
    private final PersonaRepository personaRepository;

    public ChatService(ChatRepository chatRepository,
                       MensajeRepository mensajeRepository,
                       ProductoRepository productoRepository,
                       PersonaRepository personaRepository) {
        this.chatRepository = chatRepository;
        this.mensajeRepository = mensajeRepository;
        this.productoRepository = productoRepository;
        this.personaRepository = personaRepository;
    }

    // Obtener o crear chat único por producto + interesado
    public Chat getChatByProducto(Long productoId, Long interesadoId) {
        return chatRepository.findByProducto_IdAndInteresado_Id(productoId, interesadoId)
            .orElseGet(() -> {
                Producto producto = productoRepository.findById(productoId)
                    .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado: " + productoId));
                Persona dueno = producto.getDueno();
                Persona interesado = personaRepository.findById(interesadoId)
                    .orElseThrow(() -> new IllegalArgumentException("Persona interesada no encontrada: " + interesadoId));

                Chat nuevoChat = new Chat(producto, dueno, interesado);
                return chatRepository.save(nuevoChat);
            });
    }

    // Obtener mensajes (ordenados) de un chat por su id
    public List<Mensaje> getMensajesParaUsuario(Long productoId, Long usuarioId) {
    Chat chat = getChatByProducto(productoId, usuarioId); // obtiene o crea chat
    List<Mensaje> mensajes = chat.getMensajes();

    // Calcula dinámicamente esMio según el usuario actual
    for (Mensaje m : mensajes) {
        m.setEsMio(m.getPersona().getId().equals(usuarioId));
    }
    return mensajes;
}


    // Agregar un mensaje a un chat existente por chatId
    public Mensaje agregarMensaje(Long chatId, Mensaje mensaje) {
        Chat chat = chatRepository.findById(chatId)
            .orElseThrow(() -> new IllegalArgumentException("Chat no encontrado: " + chatId));

        if (mensaje.getPersona() == null || mensaje.getPersona().getId() == null) {
            throw new IllegalArgumentException("Persona del mensaje no puede ser nula");
        }

        mensaje.setChat(chat);
        if (mensaje.getFechaEnvio() == null) {
            mensaje.setFechaEnvio(LocalDateTime.now());
        }
        return mensajeRepository.save(mensaje);
    }

    // Enviar mensaje dentro de un chat (no crea duplicados) usando producto + interesado
    public Mensaje enviarMensaje(Long productoId, Long personaId, String contenido) {
    if (contenido == null || contenido.trim().isEmpty()) {
        throw new IllegalArgumentException("Contenido del mensaje vacío");
    }

    Chat chat = getChatByProducto(productoId, personaId); // obtiene el chat
    Persona persona = personaRepository.findById(personaId)
        .orElseThrow(() -> new IllegalArgumentException("Persona no encontrada: " + personaId));

    Mensaje mensaje = new Mensaje();
    mensaje.setChat(chat);
    mensaje.setPersona(persona); // 👈 remitente real
    mensaje.setContenido(contenido);
    mensaje.setFechaEnvio(LocalDateTime.now());

    return mensajeRepository.save(mensaje);
}
}