package com.jr.app4.service;

import com.jr.app4.model.Barco;
import com.jr.app4.repository.BarcoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BarcoService {

    private final BarcoRepository barcoRepository;

    public BarcoService(BarcoRepository barcoRepository) {
        this.barcoRepository = barcoRepository;
    }

    // TRAER TODOS
    public List<Barco> traerTodos() {
        return barcoRepository.findAll();
    }

    // TRAER UNO
    public Optional<Barco> traerUno(int id) {
        return barcoRepository.findById(id);
    }

    // GUARDAR
    public Barco guardar(Barco barco) {
        return barcoRepository.save(barco);
    }
}
