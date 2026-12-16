package com.jr.app4.controller;

import com.jr.app4.model.Pirata;
import com.jr.app4.service.PirataService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pirata")
public class PirataController {

    private final PirataService pirataService;

    public PirataController(PirataService pirataService) {
        this.pirataService = pirataService;
    }

    // TRAER TODOS
    @GetMapping
    public List<Pirata> verTodos() {
        return pirataService.traerTodos();
    }

    // TRAER UNO
    @GetMapping("/{id}")
    public ResponseEntity<Pirata> traerUno(@PathVariable int id) {
        return pirataService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GUARDAR
    @PostMapping
    public ResponseEntity<Pirata> guardar(@RequestBody Pirata pirata) {
        return new ResponseEntity<>(pirataService.guardar(pirata), HttpStatus.CREATED);
    }

    // EDITAR
    @PutMapping("/{id}")
    public ResponseEntity<Pirata> editar(@PathVariable int id, @RequestBody Pirata pirata) {
        return pirataService.editar(id, pirata)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (pirataService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
