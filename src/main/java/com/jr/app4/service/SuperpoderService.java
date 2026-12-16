package com.jr.app4.service;

import com.jr.app4.model.Superpoder;
import com.jr.app4.repository.SuperpoderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SuperpoderService {

    private final SuperpoderRepository superpoderRepository;

    public SuperpoderService(SuperpoderRepository superpoderRepository) {
        this.superpoderRepository = superpoderRepository;
    }

    // TRAER TODOS
    public List<Superpoder> traerTodos() {
        return superpoderRepository.findAll();
    }

    // TRAER UNO
    public Optional<Superpoder> traerUno(int id) {
        return superpoderRepository.findById(id);
    }

    // GUARDAR
    public Superpoder guardar(Superpoder superpoder) {
        return superpoderRepository.save(superpoder);
    }
}
