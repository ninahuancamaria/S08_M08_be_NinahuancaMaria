package com.petcare.service;

import com.petcare.model.Mascota;
import com.petcare.repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MascotaService {

    @Autowired
    private MascotaRepository repository;

    public List<Mascota> listarTodas() {
        return repository.findAll();
    }

    public Optional<Mascota> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Mascota crear(Mascota mascota) {
        return repository.save(mascota);
    }

    public Mascota actualizar(Long id, Mascota datos) {
        Mascota existente = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("No encontrada: " + id));
        existente.setNombre(datos.getNombre());
        existente.setEspecie(datos.getEspecie());
        existente.setRaza(datos.getRaza());
        existente.setEdad(datos.getEdad());
        existente.setDescripcion(datos.getDescripcion());
        existente.setEstado(datos.getEstado());
        return repository.save(existente);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}