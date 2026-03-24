package com.mx.pedidos.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.pedidos.DTOs.DetallePedido;
import com.mx.pedidos.DTOs.PedidoRequest;
import com.mx.pedidos.DTOs.PedidoResponse;
import com.mx.pedidos.Service.PedidoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/Pedidos")
@CrossOrigin
public class PedidoController {

    @Autowired
    private PedidoService service;

    @PostMapping
    public ResponseEntity<PedidoResponse> create(@Valid @RequestBody PedidoRequest request){
        PedidoResponse response = service.createP(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<PedidoResponse>> read(){
        List<PedidoResponse> pedidos = service.readP();
        return ResponseEntity.ok(pedidos);
    }

    @GetMapping("/{clienteId}")
    public ResponseEntity<List<PedidoResponse>> findByCliente(@PathVariable Integer clienteId){
    List<PedidoResponse> pedidoResponses = service.findByCliente(clienteId);
    return ResponseEntity.ok(pedidoResponses);
    }

    @GetMapping("/detalle/{id}")
    public ResponseEntity<DetallePedido> getDetalle(@PathVariable Integer id){
        return ResponseEntity.ok(service.getDetallePedido(id));
    }

    @GetMapping("/pagos/{pedidoId}")
    public ResponseEntity<?> listarPagos(@PathVariable Integer pedidoId){
        return ResponseEntity.ok(service.pagoDetalles(pedidoId));
    }
}
