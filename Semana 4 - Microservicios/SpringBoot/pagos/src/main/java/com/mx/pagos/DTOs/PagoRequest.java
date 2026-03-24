package com.mx.pagos.DTOs;

import java.math.BigDecimal;

import com.mx.pagos.Entity.EEstado;
import com.mx.pagos.Entity.eMetodo;

import jakarta.validation.constraints.NotNull;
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
public class PagoRequest {
    
    @NotNull(message="El id del Pedido es obligatorio")
    private Integer pedidoId;
    @NotNull(message="El metodo es obligatorio")
    private eMetodo metodo;
    @NotNull(message="El monto es obligatorio")
    private BigDecimal monto;
    @NotNull(message="El estado es obligatorio")
    private EEstado estado;
}
