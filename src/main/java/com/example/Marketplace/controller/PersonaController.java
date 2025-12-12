package com.example.Marketplace.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.Marketplace.dto.LoginDTO;
import com.example.Marketplace.dto.RegistroDTO;
import com.example.Marketplace.model.Persona;
import com.example.Marketplace.service.PersonaService;

@RestController
@RequestMapping("/personas")
@CrossOrigin(origins = "*") 
public class PersonaController {

    private final PersonaService personaService;

    // Constructor injection (más limpio que @Autowired en campo)
    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    // Endpoint para registro
    @PostMapping("/registro")
    public ResponseEntity<?> registroUsuario(@RequestBody RegistroDTO registroDTO) {
        try {
            Persona persona = new Persona(
                    registroDTO.getNombre(),
                    registroDTO.getApellido(),
                    registroDTO.getEmail(),
                    registroDTO.getPassword()
            );
            Persona nuevaPersona = personaService.registrarUsuario(persona);
            return ResponseEntity.ok(nuevaPersona);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    // Endpoint para login
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO loginDTO) {
        boolean acceso = personaService.login(loginDTO.getEmail(), loginDTO.getPassword());

        if (acceso) {
            Persona persona = personaService.obtenerPorEmail(loginDTO.getEmail());
            return ResponseEntity.ok(persona);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Contraseña o usuario incorrecto");
        }
    }

    // Manejo centralizado de errores
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity.badRequest().body(ex.getMessage());
    }
}