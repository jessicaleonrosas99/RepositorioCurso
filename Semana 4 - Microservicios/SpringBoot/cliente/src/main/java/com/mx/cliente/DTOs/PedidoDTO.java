package com.mx.cliente.DTOs;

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
public class PedidoDTO {
    
    private Integer idPedido;
    private Integer clienteId;
    private LocalDateTime fechaPedido;
    private BigDecimal total;
    private String estado;
}
