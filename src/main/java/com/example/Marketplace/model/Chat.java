package com.example.Marketplace.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
    name = "chat",
    uniqueConstraints = @UniqueConstraint(columnNames = {"producto_id", "interesado_id"})
)
public class Chat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Dueño del producto
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "dueno_id", nullable = false)
    private Persona dueno;

    // Interesado que inicia/participa el chat
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "interesado_id", nullable = false)
    private Persona interesado;

    // Producto sobre el que se conversa
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    @OneToMany(mappedBy = "chat", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Mensaje> mensajes = new ArrayList<>();

    public Chat() {}

    public Chat(Producto producto, Persona dueno, Persona interesado) {
        this.producto = producto;
        this.dueno = dueno;
        this.interesado = interesado;
    }

    public Long getId() { return id; }
    public Persona getDueno() { return dueno; }
    public void setDueno(Persona dueno) { this.dueno = dueno; }
    public Persona getInteresado() { return interesado; }
    public void setInteresado(Persona interesado) { this.interesado = interesado; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public List<Mensaje> getMensajes() { return mensajes; }
    public void setMensajes(List<Mensaje> mensajes) { this.mensajes = mensajes; }
}