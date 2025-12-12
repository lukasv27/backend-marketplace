package com.example.Marketplace.controller;

import com.example.Marketplace.model.Producto;
import com.example.Marketplace.service.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/productos")
@CrossOrigin(origins = "*")
public class ProductoController {

    private final ProductoService productoService;

    // Constructor injection (más limpio que @Autowired en campos)
    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // Obtener todos los productos (Marketplace abierto)
    @GetMapping
    public List<Producto> getProductos() {
        return productoService.getAllProductos();
    }

    // Obtener productos de un usuario específico (Mis productos)
    @GetMapping("/persona/{personaId}")
    public List<Producto> getProductosPorPersona(@PathVariable Long personaId) {
        return productoService.getProductosPorPersona(personaId);
    }

    // Agregar producto asociado a una persona (dueño)
    @PostMapping("/{personaId}")
    public ResponseEntity<Producto> agregarProducto(
            @RequestBody Producto producto,
            @PathVariable Long personaId) {
        Producto nuevo = productoService.agregarProducto(producto, personaId);
        return ResponseEntity.ok(nuevo);
    }
}