package com.jr.app4.service;

import com.jr.app4.model.Recinto;
import com.jr.app4.repository.RecintoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class RecintoService {

    private final RecintoRepository recintoRepository;

    public RecintoService(RecintoRepository recintoRepository) {
        this.recintoRepository = recintoRepository;
    }

    // TRAER TODOS
    public List<Recinto> traerTodos() {
        return recintoRepository.findAll();
    }

    // TRAER UNO
    public Optional<Recinto> traerUno(int id) {
        return recintoRepository.findById(id);
    }

    // GUARDAR
    public Recinto guardar(Recinto recinto) {
        return recintoRepository.save(recinto);
    }

    // EDITAR (SOLO DATOS DEL RECINTO; LOS DINOSAURIOS SE MUEVEN DESDE Dinosaurio)
    public Optional<Recinto> editar(int id, Recinto recintoActualizado) {
        return recintoRepository.findById(id)
                .map(recintoExiste -> {
                    recintoExiste.setNombre(recintoActualizado.getNombre());
                    recintoExiste.setZona(recintoActualizado.getZona());
                    return recintoRepository.save(recintoExiste);
                });
    }

    // ELIMINAR (SUS DINOSAURIOS QUEDAN SIN RECINTO PARA NO ROMPER LA FK)
    @Transactional
    public boolean eliminar(int id) {
        return recintoRepository.findById(id)
                .map(recinto -> {
                    recinto.getDinosaurios().forEach(dinosaurio -> dinosaurio.setRecinto(null));
                    recintoRepository.delete(recinto);
                    return true;
                })
                .orElse(false);
    }
}
