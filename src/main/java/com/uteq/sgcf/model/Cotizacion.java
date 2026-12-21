
package com.uteq.sgcf.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Cotizacion {

    private Long id;
    private String numero;
    private String cliente;
    private String descripcion;
    private LocalDate fechaSolicitud;
    private LocalDate fechaValidez;
    private BigDecimal subtotal;
    private BigDecimal iva;
    private BigDecimal total;
    private String estado;

    public Cotizacion(Long id, String numero, String cliente,
                      String descripcion, LocalDate fechaSolicitud,
                      LocalDate fechaValidez, BigDecimal subtotal,
                      BigDecimal iva, BigDecimal total, String estado) {
        this.id = id;
        this.numero = numero;
        this.cliente = cliente;
        this.descripcion = descripcion;
        this.fechaSolicitud = fechaSolicitud;
        this.fechaValidez = fechaValidez;
        this.subtotal = subtotal;
        this.iva = iva;
        this.total = total;
        this.estado = estado;
    }

    public Long getId() {
        return id;
    }

    public String getNumero() {
        return numero;
    }

    public String getCliente() {
        return cliente;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDate getFechaSolicitud() {
        return fechaSolicitud;
    }

    public LocalDate getFechaValidez() {
        return fechaValidez;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getIva() {
        return iva;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public String getEstado() {
        return estado;
    }
}
