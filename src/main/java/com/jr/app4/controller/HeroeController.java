package com.jr.app4.controller;

import com.jr.app4.model.Heroe;
import com.jr.app4.service.HeroeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/heroe")
public class HeroeController {

    private final HeroeService heroeService;

    public HeroeController(HeroeService heroeService) {
        this.heroeService = heroeService;
    }

    // TRAER TODOS
    @GetMapping
    public List<Heroe> verTodos() {
        return heroeService.traerTodos();
    }

    // BUSCAR POR SUPERPODER: /api/heroe/poder?nombre=Vuelo
    @GetMapping("/poder")
    public List<Heroe> buscarPorPoder(@RequestParam String nombre) {
        return heroeService.buscarPorPoder(nombre);
    }

    // TRAER UNO
    @GetMapping("/{id}")
    public ResponseEntity<Heroe> traerUno(@PathVariable int id) {
        return heroeService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GUARDAR
    @PostMapping
    public ResponseEntity<Heroe> guardar(@RequestBody Heroe heroe) {
        return new ResponseEntity<>(heroeService.guardar(heroe), HttpStatus.CREATED);
    }

    // EDITAR
    @PutMapping("/{id}")
    public ResponseEntity<Heroe> editar(@PathVariable int id, @RequestBody Heroe heroe) {
        return heroeService.editar(id, heroe)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        if (heroeService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
