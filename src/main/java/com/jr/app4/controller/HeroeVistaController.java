package com.jr.app4.controller;

import com.jr.app4.service.HeroeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/heroes")
public class HeroeVistaController {

    private final HeroeService heroeService;

    public HeroeVistaController(HeroeService heroeService) {
        this.heroeService = heroeService;
    }

    // LISTA
    @GetMapping
    public String lista(Model model) {
        model.addAttribute("titulo", "Liga de Héroes Andinos");
        model.addAttribute("heroes", heroeService.traerTodos());
        return "heroes/lista";
    }

    // BUSCADOR POR SUPERPODER (REUTILIZA LA PLANTILLA DE LA LISTA)
    @GetMapping("/buscar")
    public String buscar(@RequestParam String nombre, Model model) {
        model.addAttribute("titulo", "Héroes con el poder: " + nombre);
        model.addAttribute("heroes", heroeService.buscarPorPoder(nombre));
        model.addAttribute("nombre", nombre);
        return "heroes/lista";
    }

    // DETALLE
    @GetMapping("/{id}")
    public String detalle(@PathVariable int id, Model model) {
        return heroeService.traerUno(id)
                .map(heroe -> {
                    model.addAttribute("heroe", heroe);
                    return "heroes/detalle";
                })
                .orElse("redirect:/heroes");
    }
}
