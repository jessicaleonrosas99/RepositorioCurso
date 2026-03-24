package com.mx.pedidos.FeingConfig;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mx.pedidos.DTOs.PagoDTO;

@FeignClient(name="pagos", url="http://localhost:8015/Pago")
public interface PedidoFeignConfig {

    @GetMapping("/listarPorPedido/{pedidoId}")
    public List<PagoDTO> listarPedidos(@PathVariable Integer pedidoId);
}
