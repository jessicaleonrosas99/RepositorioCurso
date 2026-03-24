package com.mx.cliente.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.cliente.DTOs.clienteRequest;
import com.mx.cliente.DTOs.clienteResponse;
import com.mx.cliente.Service.ClienteService;

import jakarta.validation.Valid;


@RestController
@RequestMapping(path = "/Cliente")
@CrossOrigin
public class ClienteContoller {

    private final ClienteService service;

    public ClienteContoller(ClienteService service){
        this.service=service;
    }

    @PostMapping
    public ResponseEntity<clienteResponse> create(@Valid @RequestBody clienteRequest request){
        //@valid activa las reglas de validacion definidas en el DTO de clienteRequest
        clienteResponse response = service.createCliente(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<clienteResponse>> read(){
        List<clienteResponse> clientes = service.readClientes();
        return ResponseEntity.ok(clientes);
    }

    //BUSCAR
    @GetMapping("/{id}")
    public ResponseEntity<clienteResponse> find(@PathVariable Integer id) {
        clienteResponse response = service.findCliente(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<clienteResponse>update(@PathVariable Integer id,
    @Valid @RequestBody clienteRequest request){
        clienteResponse response = service.updateCliente(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity <?> delete(@PathVariable Integer id){
        service.deleteCliente(id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
    
    @GetMapping("/pedidos/{clienteId}")
    public ResponseEntity<?> listarPedidos(@PathVariable Integer clienteId){
        Map<String, Object> listado = service.Detalle(clienteId);
        return ResponseEntity.ok(listado);
    }
}
