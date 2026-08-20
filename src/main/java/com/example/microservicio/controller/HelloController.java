package com.example.microservicio.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class HelloController {

    /**
     * Endpoint GET /hello
     * 
     * Ejemplos de consumo:
     * - http://localhost:8080/hello?name=Juan
     *   Respuesta: {"mensaje": "¡Hola, Juan!"}
     * 
     * - http://localhost:8080/hello
     *   Respuesta: {"mensaje": "¡Hola, Visitante!"}
     */
    @GetMapping("/hello")
    public Map<String, String> sayHello(@RequestParam(value = "name", defaultValue = "Visitante") String name) {
        Map<String, String> response = new HashMap<>();
        response.put("mensaje", "¡Hola, " + name + "!");
        return response;
    }
}
