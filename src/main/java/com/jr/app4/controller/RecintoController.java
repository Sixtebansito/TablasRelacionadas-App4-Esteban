package com.jr.app4.controller;

import com.jr.app4.model.Recinto;
import com.jr.app4.service.RecintoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recinto")
public class RecintoController {

    private final RecintoService recintoService;

    public RecintoController(RecintoService recintoService) {
        this.recintoService = recintoService;
    }

    // TRAER TODOS
    @GetMapping
    public List<Recinto> verTodos() {
        return recintoService.traerTodos();
    }

    // TRAER UNO
    @GetMapping("/{id}")
    public ResponseEntity<Recinto> traerUno(@PathVariable int id) {
        return recintoService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GUARDAR
    @PostMapping
    public ResponseEntity<Recinto> guardar(@RequestBody Recinto recinto) {
        return new ResponseEntity<>(recintoService.guardar(recinto), HttpStatus.CREATED);
    }

    // EDITAR
    @PutMapping("/{id}")
    public ResponseEntity<Recinto> editar(@PathVariable int id, @RequestBody Recinto recinto) {
        return recintoService.editar(id, recinto)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (recintoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
