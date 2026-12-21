
package com.uteq.sgcf.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String inicio() {
        return "Bienvenido al Sistema de Gestión de Cotizaciones";
    }
}
