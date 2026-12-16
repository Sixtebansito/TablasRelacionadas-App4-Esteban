package com.jr.app4.controller;

import com.jr.app4.service.RecintoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/recintos")
public class RecintoVistaController {

    private final RecintoService recintoService;

    public RecintoVistaController(RecintoService recintoService) {
        this.recintoService = recintoService;
    }

    // LISTA DE RECINTOS CON SUS DINOSAURIOS
    @GetMapping
    public String lista(Model model) {
        model.addAttribute("recintos", recintoService.traerTodos());
        return "recintos/lista";
    }
}
