package com.jr.app4.controller;

import com.jr.app4.model.Dinosaurio;
import com.jr.app4.service.DinosaurioService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dinosaurio")
public class DinosaurioController {

    private final DinosaurioService dinosaurioService;

    public DinosaurioController(DinosaurioService dinosaurioService) {
        this.dinosaurioService = dinosaurioService;
    }

    // TRAER TODOS
    @GetMapping
    public List<Dinosaurio> verTodos() {
        return dinosaurioService.traerTodos();
    }

    // TRAER UNO
    @GetMapping("/{id}")
    public ResponseEntity<Dinosaurio> traerUno(@PathVariable int id) {
        return dinosaurioService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GUARDAR
    @PostMapping
    public ResponseEntity<Dinosaurio> guardar(@RequestBody Dinosaurio dinosaurio) {
        return new ResponseEntity<>(dinosaurioService.guardar(dinosaurio), HttpStatus.CREATED);
    }

    // EDITAR
    @PutMapping("/{id}")
    public ResponseEntity<Dinosaurio> editar(@PathVariable int id, @RequestBody Dinosaurio dinosaurio) {
        return dinosaurioService.editar(id, dinosaurio)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (dinosaurioService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
