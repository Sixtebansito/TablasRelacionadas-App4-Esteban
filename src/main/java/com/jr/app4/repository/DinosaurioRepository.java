package com.jr.app4.repository;

import com.jr.app4.model.Dinosaurio;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DinosaurioRepository extends JpaRepository<Dinosaurio, Integer> {
}
