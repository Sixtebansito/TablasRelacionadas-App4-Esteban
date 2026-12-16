package com.jr.app4.controller;

import com.jr.app4.model.Barco;
import com.jr.app4.service.BarcoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/barco")
public class BarcoController {

    private final BarcoService barcoService;

    public BarcoController(BarcoService barcoService) {
        this.barcoService = barcoService;
    }

    // TRAER TODOS
    @GetMapping
    public List<Barco> verTodos() {
        return barcoService.traerTodos();
    }

    // TRAER UNO
    @GetMapping("/{id}")
    public ResponseEntity<Barco> traerUno(@PathVariable int id) {
        return barcoService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GUARDAR
    @PostMapping
    public ResponseEntity<Barco> guardar(@RequestBody Barco barco) {
        return new ResponseEntity<>(barcoService.guardar(barco), HttpStatus.CREATED);
    }
}
