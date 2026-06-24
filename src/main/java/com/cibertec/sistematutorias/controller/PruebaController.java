package com.cibertec.sistematutorias.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PruebaController {

    @GetMapping("/prueba")
    public String prueba() {
        return "PRUEBA FUNCIONA CORRECTAMENTE";
    }
}