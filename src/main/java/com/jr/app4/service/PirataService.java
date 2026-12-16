package com.jr.app4.service;

import com.jr.app4.model.Barco;
import com.jr.app4.model.Pirata;
import com.jr.app4.repository.BarcoRepository;
import com.jr.app4.repository.PirataRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PirataService {

    private final PirataRepository pirataRepository;
    private final BarcoRepository barcoRepository;

    public PirataService(PirataRepository pirataRepository, BarcoRepository barcoRepository) {
        this.pirataRepository = pirataRepository;
        this.barcoRepository = barcoRepository;
    }

    // TRAER TODOS
    public List<Pirata> traerTodos() {
        return pirataRepository.findAll();
    }

    // TRAER UNO
    public Optional<Pirata> traerUno(int id) {
        return pirataRepository.findById(id);
    }

    // GUARDAR
    public Pirata guardar(Pirata pirata) {
        pirata.setBarco(buscarBarco(pirata.getBarco()));
        return pirataRepository.save(pirata);
    }

    // EDITAR (TAMBIEN PERMITE CAMBIAR DE BARCO)
    public Optional<Pirata> editar(int id, Pirata pirataActualizado) {
        return pirataRepository.findById(id)
                .map(pirataExiste -> {
                    pirataExiste.setNombre(pirataActualizado.getNombre());
                    pirataExiste.setRecompensa(pirataActualizado.getRecompensa());
                    pirataExiste.setBarco(buscarBarco(pirataActualizado.getBarco()));
                    return pirataRepository.save(pirataExiste);
                });
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        if (pirataRepository.existsById(id)) {
            pirataRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // SI NO LLEGA BARCO (O NO EXISTE) EL PIRATA QUEDA NAUFRAGO
    private Barco buscarBarco(Barco barco) {
        if (barco == null || barco.getId() == 0) {
            return null;
        }
        return barcoRepository.findById(barco.getId()).orElse(null);
    }
}
