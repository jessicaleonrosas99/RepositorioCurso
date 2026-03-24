package com.mx.pedidos.DTOs;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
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
public class PedidoRequest {

    @NotNull(message = "El id del Cliente no debe ir vacio") //no nulos
    private Integer clienteId;
    @NotNull(message = "El total no debe ir vacio")
    private BigDecimal total;
    @NotNull(message = "El estado es obligatorio")
    @Pattern(regexp = "PENDIENTE|PROCESANDO|ENTREGADO|CANCELADO", message = "El estado solo puede ser: PENDIENTE,PROCESANDO")
    private String estado;
    @NotNull(message = "El producto es obligatorio")
    private Integer productoId;
}
