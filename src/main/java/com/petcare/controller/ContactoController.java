package com.petcare.controller;

import com.petcare.dto.ContactoDTO;
import com.petcare.model.Contacto;
import com.petcare.service.ContactoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contactos")
@CrossOrigin(origins = "http://localhost:4200")
public class ContactoController {

    @Autowired
    private ContactoService service;

    // GET - listar todos
    @GetMapping
    public List<Contacto> listar() {
        return service.listarTodos();
    }

    // GET - buscar por id
    @GetMapping("/{id}")
    public ResponseEntity<Contacto> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    // POST - crear (recibe DTO del frontend)
    @PostMapping
    public ResponseEntity<Contacto> crear(@RequestBody ContactoDTO dto) {
        return ResponseEntity.ok(service.crear(dto));
    }

    // DELETE - eliminar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
