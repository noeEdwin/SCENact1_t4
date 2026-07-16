package com.noe.spring.actividad1.springboot_prograweb.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class EjemploController {
    
    @GetMapping("/detalles_info")
    public String info(){
        return "detalles_info";
    }
}
