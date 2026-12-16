package com.jr.app4.controller;

import com.jr.app4.model.Superpoder;
import com.jr.app4.service.SuperpoderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/superpoder")
public class SuperpoderController {

    private final SuperpoderService superpoderService;

    public SuperpoderController(SuperpoderService superpoderService) {
        this.superpoderService = superpoderService;
    }

    // TRAER TODOS
    @GetMapping
    public List<Superpoder> verTodos() {
        return superpoderService.traerTodos();
    }

    // TRAER UNO
    @GetMapping("/{id}")
    public ResponseEntity<Superpoder> traerUno(@PathVariable int id) {
        return superpoderService.traerUno(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // GUARDAR
    @PostMapping
    public ResponseEntity<Superpoder> guardar(@RequestBody Superpoder superpoder) {
        return new ResponseEntity<>(superpoderService.guardar(superpoder), HttpStatus.CREATED);
    }
}
