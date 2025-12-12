package com.example.Marketplace.service;

import com.example.Marketplace.model.Producto;
import com.example.Marketplace.model.Persona;
import com.example.Marketplace.repository.ProductoRepository;
import com.example.Marketplace.repository.PersonaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final PersonaRepository personaRepository;

    // Constructor injection (más limpio que @Autowired en campos)
    public ProductoService(ProductoRepository productoRepository, PersonaRepository personaRepository) {
        this.productoRepository = productoRepository;
        this.personaRepository = personaRepository;
    }

    // Obtener todos los productos
    public List<Producto> getAllProductos() {
        return productoRepository.findAll();
    }

    // Agregar producto asociado a una persona (dueño)
    public Producto agregarProducto(Producto producto, Long personaId) {
        Persona dueno = personaRepository.findById(personaId)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada"));
        producto.setDueno(dueno); // 👈 usa setDueno, no setDueño
        return productoRepository.save(producto);
    }
    public List<Producto> getProductosPorPersona(Long personaId) {
    return productoRepository.findByDueno_Id(personaId);
}

}