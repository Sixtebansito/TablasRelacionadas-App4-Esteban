package com.jr.app4.service;

import com.jr.app4.model.Heroe;
import com.jr.app4.model.Superpoder;
import com.jr.app4.repository.HeroeRepository;
import com.jr.app4.repository.SuperpoderRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class HeroeService {

    private final HeroeRepository heroeRepository;
    private final SuperpoderRepository superpoderRepository;

    public HeroeService(HeroeRepository heroeRepository, SuperpoderRepository superpoderRepository) {
        this.heroeRepository = heroeRepository;
        this.superpoderRepository = superpoderRepository;
    }

    // TRAER TODOS
    public List<Heroe> traerTodos() {
        return heroeRepository.findAll();
    }

    // TRAER UNO
    public Optional<Heroe> traerUno(int id) {
        return heroeRepository.findById(id);
    }

    // GUARDAR
    public Heroe guardar(Heroe heroe) {
        heroe.setSuperpoderes(buscarSuperpoderes(heroe.getSuperpoderes()));
        return heroeRepository.save(heroe);
    }

    // EDITAR (TAMBIEN CAMBIA SUS SUPERPODERES)
    public Optional<Heroe> editar(int id, Heroe heroeActualizado) {
        return heroeRepository.findById(id)
                .map(heroeExiste -> {
                    heroeExiste.setAlias(heroeActualizado.getAlias());
                    heroeExiste.setCiudad(heroeActualizado.getCiudad());
                    heroeExiste.setSuperpoderes(buscarSuperpoderes(heroeActualizado.getSuperpoderes()));
                    return heroeRepository.save(heroeExiste);
                });
    }

    // ELIMINAR
    public boolean eliminar(int id) {
        if (heroeRepository.existsById(id)) {
            heroeRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // BUSCAR POR SUPERPODER
    public List<Heroe> buscarPorPoder(String nombre) {
        return heroeRepository.findBySuperpoderesNombre(nombre);
    }

    // CONVIERTE [{"id":1},{"id":3}] EN LOS SUPERPODERES REALES DE LA BASE
    private List<Superpoder> buscarSuperpoderes(List<Superpoder> superpoderes) {
        if (superpoderes == null || superpoderes.isEmpty()) {
            return new ArrayList<>();
        }
        List<Integer> ids = superpoderes.stream().map(Superpoder::getId).toList();
        return new ArrayList<>(superpoderRepository.findAllById(ids));
    }
}
