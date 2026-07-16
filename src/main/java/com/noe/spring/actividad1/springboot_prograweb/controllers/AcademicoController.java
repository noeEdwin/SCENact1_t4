package com.noe.spring.actividad1.springboot_prograweb.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/prograWeb")
public class AcademicoController {

    @GetMapping("/materias")
    public List<Map<String, Object>> obtenerMaterias() {
        return List.of(
                Map.of("nombre", "Programacion Web", "créditos", 5),
                Map.of("nombre", "Matemáticas Discretas", "créditos", 5),
                Map.of("nombre", "Ingenieria de Software", "créditos", 4));
    }

    @GetMapping("/estado")
    public Map<String, Object> obtenerEstado() {
        return Map.of(
                "alumno", "Sánchez Chávez Edwin Noé",
                "Número de Control", 23161127,
                "Carrera", "Ingeniería en sistemas");
    }

    @GetMapping("/calificaciones")
    public Map<String, Object> obtenerCalificaciones() {
        return Map.of(
                "U1", 100,
                "U2", 100,
                "U3", 100,
                "U4", 100,
                "U5", 100);
    }
}
