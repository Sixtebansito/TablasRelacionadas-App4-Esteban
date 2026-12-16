package com.jr.app4.repository;

import com.jr.app4.model.Heroe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface HeroeRepository extends JpaRepository<Heroe, Integer> {

    // HEROES QUE TIENEN UN SUPERPODER CON ESE NOMBRE
    List<Heroe> findBySuperpoderesNombre(String nombre);
}
