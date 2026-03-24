package com.mx.pedidos.DTOs;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DetallePedido {

    private Integer idPedido;
    private Integer clienteId;
    private Integer productoId;
    private String estado;
    private Object producto; 
}
