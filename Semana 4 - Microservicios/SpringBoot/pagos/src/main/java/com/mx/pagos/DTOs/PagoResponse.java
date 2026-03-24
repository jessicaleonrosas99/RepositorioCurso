package com.mx.pagos.DTOs;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.mx.pagos.Entity.EEstado;
import com.mx.pagos.Entity.eMetodo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class PagoResponse {

    private Integer pedidoId;
    private eMetodo metodo;
    private LocalDateTime fechaPago;
    private BigDecimal monto;
    private EEstado estado;


}
