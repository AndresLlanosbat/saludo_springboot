package com.ejemplo.saludo.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/saludo")
public class SaludoController {

    @GetMapping
    public String saludoGet() {
        return "Hola 👋 Bienvenido a Spring Boot";
    }

    @PostMapping
    public String saludoPost(@RequestBody String nombre) {
        return "Hola " + nombre + " 👋 Bienvenido";
    }
}
