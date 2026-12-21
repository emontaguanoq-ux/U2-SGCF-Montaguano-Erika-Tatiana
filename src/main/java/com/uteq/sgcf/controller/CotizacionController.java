
package com.uteq.sgcf.controller;

import com.uteq.sgcf.dto.CotizacionRequestDTO;
import com.uteq.sgcf.dto.CotizacionResponseDTO;
import com.uteq.sgcf.service.CotizacionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cotizaciones")
public class CotizacionController {

    private final CotizacionService cotizacionService;

    public CotizacionController(CotizacionService cotizacionService) {
        this.cotizacionService = cotizacionService;
    }

    @PostMapping
    public CotizacionResponseDTO registrar(
            @RequestBody CotizacionRequestDTO datos) {
        return cotizacionService.registrar(datos);
    }

    @GetMapping
    public List<CotizacionResponseDTO> listar() {
        return cotizacionService.listar();
    }

    @GetMapping("/{id}")
    public CotizacionResponseDTO buscarPorId(@PathVariable Long id) {
        return cotizacionService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public CotizacionResponseDTO actualizar(
            @PathVariable Long id,
            @RequestBody CotizacionRequestDTO datos) {
        return cotizacionService.actualizar(id, datos);
    }

    @DeleteMapping("/{id}")
    public String eliminar(@PathVariable Long id) {
        cotizacionService.eliminar(id);
        return "Cotización eliminada correctamente";
    }
}
