
package com.uteq.sgcf.service;

import com.uteq.sgcf.dto.CotizacionRequestDTO;
import com.uteq.sgcf.dto.CotizacionResponseDTO;
import com.uteq.sgcf.model.Cotizacion;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class CotizacionServiceImpl implements CotizacionService {

    private final List<Cotizacion> cotizaciones = new ArrayList<>();

    private final AtomicLong contador = new AtomicLong(1);

    @Override
    public CotizacionResponseDTO registrar(CotizacionRequestDTO datos) {

        validarDatos(datos);
        validarNumeroDuplicado(datos.numero(), null);

        Long id = contador.getAndIncrement();

        BigDecimal total = datos.subtotal().add(datos.iva());

        Cotizacion cotizacion = new Cotizacion(
                id,
                datos.numero(),
                datos.cliente(),
                datos.descripcion(),
                datos.fechaSolicitud(),
                datos.fechaValidez(),
                datos.subtotal(),
                datos.iva(),
                total,
                datos.estado()
        );

        cotizaciones.add(cotizacion);

        return convertirDTO(cotizacion);
    }

    @Override
    public List<CotizacionResponseDTO> listar() {

        return cotizaciones.stream()
                .map(this::convertirDTO)
                .toList();
    }

    @Override
    public CotizacionResponseDTO buscarPorId(Long id) {

        Cotizacion cotizacion = buscarCotizacion(id);

        return convertirDTO(cotizacion);
    }

    @Override
    public CotizacionResponseDTO actualizar(
            Long id, CotizacionRequestDTO datos) {

        validarDatos(datos);

        Cotizacion anterior = buscarCotizacion(id);

        validarNumeroDuplicado(datos.numero(), id);

        BigDecimal total = datos.subtotal().add(datos.iva());

        Cotizacion actualizada = new Cotizacion(
                id,
                datos.numero(),
                datos.cliente(),
                datos.descripcion(),
                datos.fechaSolicitud(),
                datos.fechaValidez(),
                datos.subtotal(),
                datos.iva(),
                total,
                datos.estado()
        );

        cotizaciones.set(cotizaciones.indexOf(anterior), actualizada);

        return convertirDTO(actualizada);
    }

    @Override
    public void eliminar(Long id) {

        Cotizacion cotizacion = buscarCotizacion(id);

        cotizaciones.remove(cotizacion);
    }

    private Cotizacion buscarCotizacion(Long id) {

        return cotizaciones.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "No existe una cotización con el ID: " + id
                        )
                );
    }

    private void validarDatos(CotizacionRequestDTO datos) {

        if (datos == null) {
            throw new IllegalArgumentException(
                    "Los datos de la cotización son obligatorios."
            );
        }

        if (datos.numero() == null || datos.numero().isBlank()
                || datos.cliente() == null || datos.cliente().isBlank()
                || datos.descripcion() == null || datos.descripcion().isBlank()
                || datos.estado() == null || datos.estado().isBlank()) {

            throw new IllegalArgumentException(
                    "Los campos de texto son obligatorios."
            );
        }

        if (datos.fechaSolicitud() == null
                || datos.fechaValidez() == null) {

            throw new IllegalArgumentException(
                    "Las fechas son obligatorias."
            );
        }

        if (!datos.fechaValidez().isAfter(datos.fechaSolicitud())) {

            throw new IllegalArgumentException(
                    "La fecha de validez debe ser posterior a la fecha de solicitud."
            );
        }

        if (datos.subtotal() == null || datos.iva() == null
                || datos.subtotal().compareTo(BigDecimal.ZERO) < 0
                || datos.iva().compareTo(BigDecimal.ZERO) < 0) {

            throw new IllegalArgumentException(
                    "El subtotal y el IVA no pueden ser negativos ni nulos."
            );
        }
    }

    private void validarNumeroDuplicado(String numero, Long idExcluir) {

        boolean existe = cotizaciones.stream()
                .anyMatch(c -> c.getNumero().equalsIgnoreCase(numero)
                        && !c.getId().equals(idExcluir));

        if (existe) {
            throw new IllegalArgumentException(
                    "Ya existe una cotización con el número: " + numero
            );
        }
    }

    private CotizacionResponseDTO convertirDTO(Cotizacion cotizacion) {

        return new CotizacionResponseDTO(
                cotizacion.getId(),
                cotizacion.getNumero(),
                cotizacion.getCliente(),
                cotizacion.getDescripcion(),
                cotizacion.getFechaSolicitud(),
                cotizacion.getFechaValidez(),
                cotizacion.getSubtotal(),
                cotizacion.getIva(),
                cotizacion.getTotal(),
                cotizacion.getEstado()
        );
    }
}
