package com.mx.pedidos.DTOs;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class PagoDTO {

    private Integer pedidoId;
    private String metodo;
    private LocalDateTime fechaPago;
    private BigDecimal monto;
    private String estado;

}
