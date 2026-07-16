package com.noe.spring.actividad1.springboot_prograweb.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/proyecto")
public class ProyectoController {

    @GetMapping("/nombre")
    public String obtenerNombre() {
        return "Spring Boot - Programacion Web - SCEN";
    }
}
