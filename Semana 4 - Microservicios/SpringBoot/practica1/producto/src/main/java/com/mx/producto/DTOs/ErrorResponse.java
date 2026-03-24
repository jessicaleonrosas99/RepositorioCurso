package com.mx.producto.DTOs;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor // Constructor vacío 
@AllArgsConstructor // Constructor con todos los campos
@Getter
@Setter
@ToString // Permite imprimir el objeto como texto
@Builder // Permite construir el objeto de forma más limpia
public class ErrorResponse {

    // Fecha y hora del error (ej: "2026-03-19T10:30:00")
    private String timestamp;
    private int status; // Código HTTP del error (ej: 400, 404, 500)
    private String message; // Mensaje general del error
    private Map<String, String> errors; // Lista de errores específicos en formato clave-valor

}
