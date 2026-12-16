package com.jr.app4.controller;

import com.jr.app4.model.Barco;
import com.jr.app4.model.Pirata;
import com.jr.app4.service.BarcoService;
import com.jr.app4.service.PirataService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/piratas")
public class PirataVistaController {

    private final PirataService pirataService;
    private final BarcoService barcoService;

    public PirataVistaController(PirataService pirataService, BarcoService barcoService) {
        this.pirataService = pirataService;
        this.barcoService = barcoService;
    }

    // LISTA
    @GetMapping
    public String lista(Model model) {
        model.addAttribute("piratas", pirataService.traerTodos());
        return "piratas/lista";
    }

    // NUEVO
    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("pirata", new Pirata());
        model.addAttribute("barcos", barcoService.traerTodos());
        return "piratas/formulario";
    }

    // EDITAR
    @GetMapping("/editar/{id}")
    public String editar(@PathVariable int id, Model model) {
        return pirataService.traerUno(id)
                .map(pirata -> {
                    model.addAttribute("pirata", pirata);
                    model.addAttribute("barcos", barcoService.traerTodos());
                    return "piratas/formulario";
                })
                .orElse("redirect:/piratas");
    }

    // GUARDAR (NUEVO O EDITADO). barcoId = 0 SIGNIFICA NAUFRAGO
    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Pirata pirata,
                          @RequestParam(defaultValue = "0") int barcoId) {
        Barco barco = new Barco();
        barco.setId(barcoId);
        pirata.setBarco(barco);

        if (pirata.getId() == 0) {
            pirataService.guardar(pirata);
        } else {
            pirataService.editar(pirata.getId(), pirata);
        }
        return "redirect:/piratas";
    }

    // ELIMINAR
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable int id) {
        pirataService.eliminar(id);
        return "redirect:/piratas";
    }
}
