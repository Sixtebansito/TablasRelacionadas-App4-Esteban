package com.jr.app4.service;

import com.jr.app4.model.Dinosaurio;
import com.jr.app4.model.Recinto;
import com.jr.app4.repository.DinosaurioRepository;
import com.jr.app4.repository.RecintoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DinosaurioService {

    private final DinosaurioRepository dinosaurioRepository;
    private final RecintoRepository recintoRepository;

    public DinosaurioService(DinosaurioRepository dinosaurioRepository, RecintoRepository recintoRepository) {
        this.dinosaurioRepository = dinosaurioRepository;
        this.recintoRepository = recintoRepository;
    }

    // TRAER TODOS
    public List<Dinosaurio> traerTodos() {
        return dinosaurioRepository.findAll();
    }

    // TRAER UNO
    public Optional<Dinosaurio> traerUno(int id) {
        return dinosaurioRepository.findById(id);
    }

    // GUARDAR
    public Dinosaurio guardar(Dinosaurio dinosaurio) {
        dinosaurio.setRecinto(buscarRecinto(dinosaurio.getRecinto()));
        return dinosaurioRepository.save(dinosaurio);
    }

    // EDITAR (AQUI SE MUEVE UN DINOSAURIO A OTRO RECINTO)
    public Optional<Dinosaurio> editar(int id, Dinosaurio dinosaurioActualizado) {
        return dinosaurioRepository.findById(id)
                .map(dinosaurioExiste -> {
                    dinosaurioExiste.setNombre(dinosaurioActualizado.getNombre());
                    dinosaurioExiste.setEspecie(dinosaurioActualizado.getEspecie());
                    dinosaurioExiste.setPeligrosidad(dinosaurioActualizado.getPeligrosidad());
                    dinosaurioExiste.setRecinto(buscarRecinto(dinosaurioActualizado.getRecinto()));
                    return dinosaurioRepository.save(dinosaurioExiste);
                });
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        if (dinosaurioRepository.existsById(id)) {
            dinosaurioRepository.deleteById(id);
            return true;
        }
        return false;
    }

    private Recinto buscarRecinto(Recinto recinto) {
        if (recinto == null || recinto.getId() == 0) {
            return null;
        }
        return recintoRepository.findById(recinto.getId()).orElse(null);
    }
}
