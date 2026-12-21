package com.uteq.sgcf.controller;

import com.uteq.sgcf.service.CotizacionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VistaController {

    private final CotizacionService cotizacionService;

    public VistaController(CotizacionService cotizacionService) {
        this.cotizacionService = cotizacionService;
    }

    @GetMapping("/vista/cotizaciones")
    public String mostrarCotizaciones(Model model) {
        model.addAttribute("cotizaciones",
                cotizacionService.listar());

        return "cotizaciones";
    }
}