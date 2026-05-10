package com.example.simpleapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HolaMundoController {

    @GetMapping("/adios")
    public String holaMundo() {
        return "¡Hola Mundo desde Spring Boot!";
    }

    @GetMapping("/saludo")
    public String saludo() {
        return "¡ mei dAPI!";
    }

    @GetMapping("/persona")
    public Persona getPersona() {
        Persona persona = new Persona();
        persona.nombre = "Javier";
        persona.edad = 25;
        persona.ciudad = "Guadalajara";
        return persona;
    }

}