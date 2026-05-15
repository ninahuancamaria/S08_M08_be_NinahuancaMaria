package com.petcare.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.petcare.dto.ContactoDTO;
import com.petcare.model.Contacto;
import com.petcare.repository.ContactoRepository;

@Service
public class ContactoService {

    @Autowired
    private ContactoRepository repository;

    public List<Contacto> listarTodos() {
        return repository.findAll();
    }

    public Optional<Contacto> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Contacto crear(ContactoDTO dto) {
        Contacto contacto = new Contacto();
        contacto.setNombre(dto.getNombre());
        contacto.setEmail(dto.getEmail());
        contacto.setTelefono(dto.getTelefono());
        contacto.setMascota(dto.getMascota());
        contacto.setServicio(dto.getServicio());
        contacto.setMensaje(dto.getMensaje());
        return repository.save(contacto);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}
