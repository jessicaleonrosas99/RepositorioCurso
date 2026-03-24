package com.mx.pagos.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.pagos.DTOs.PagoRequest;
import com.mx.pagos.DTOs.PagoResponse;
import com.mx.pagos.Service.PagoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RestController
@RequestMapping("/Pago")
//@CrossOrigin
@RequiredArgsConstructor
public class PagoController {

    private final PagoService service;

    @GetMapping
    public ResponseEntity<List<PagoResponse>>listar(){
        List<PagoResponse> pagos = service.readPagos();
        return ResponseEntity.ok(pagos);
    }

    @PostMapping
    public ResponseEntity<PagoResponse> guardar(@Valid @RequestBody PagoRequest request){
        PagoResponse response = service.createPago(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("listarPorPedido/{pedidoId}")
    public ResponseEntity<List<PagoResponse>> listarPedido(@PathVariable Integer pedidoId){
        List<PagoResponse>pedidos = service.findByPedidoId(pedidoId);
        return ResponseEntity.ok(pedidos);
    }

}
