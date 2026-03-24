package com.mx.producto.DTOs;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class productoRequest {
     // ID del producto
    private Integer idProducto;

     // No permite null, vacío o espacios
    @NotBlank(message ="El nombre es obligatorio")
    // Longitud mínima 1 y máxima 100 caracteres
    @Size(min = 1, max = 100, message = "El nombre no puede tener más de 100 caracteres")
    private String nombre;

    // Máximo 100 caracteres
    @Size(max = 100, message = "La descripción no puede tener más de 100 caracteres")
    private String descripcion;

    // No permite null (para números se usa NotNull, no NotBlank)
    @NotNull(message = "El precio es obligatorio")
    // Valor mínimo permitido (no negativos)
    @Min(value = 0, message = "El precio no puede ser negativo")
    private Integer precio;

     // No permite null
    @NotNull(message = "El stock es obligatorio")
    // No permite números negativos
    @Min(value = 0, message = "El stock no puede ser negativo")
    private Integer stock;

    // Categoría opcional
    // Máximo 100 caracteres
    @Size(max = 100, message = "La categoría no puede tener más de 100 caracteres")
    private String categoria;

    // Borrado lógico
    private LocalDateTime deleteAt;
    
}
