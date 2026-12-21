
package com.uteq.sgcf.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CotizacionRequestDTO(
        String numero,
        String cliente,
        String descripcion,
        LocalDate fechaSolicitud,
        LocalDate fechaValidez,
        BigDecimal subtotal,
        BigDecimal iva,
        String estado
) {
}
