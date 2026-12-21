
package com.uteq.sgcf.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> manejarError(
            IllegalArgumentException ex) {

        String mensaje = ex.getMessage();

        // Error cuando no existe una cotización
        if (mensaje != null &&
                mensaje.startsWith("No existe una cotización")) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("error", mensaje));
        }

        // Error cuando el número de cotización está duplicado
        if (mensaje != null &&
                mensaje.startsWith("Ya existe una cotización")) {

            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("error", mensaje));
        }

        // Error cuando los datos enviados son incorrectos
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(Map.of("error",
                        mensaje == null ? "Datos inválidos" : mensaje));
    }
}
