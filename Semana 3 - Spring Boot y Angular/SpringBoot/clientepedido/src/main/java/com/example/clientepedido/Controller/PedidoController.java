package com.example.clientepedido.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.clientepedido.Dominio.Pedido;
import com.example.clientepedido.Service.PedidoServiceImp;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController //gestiona y retorna respuestas http
@RequestMapping(path = "api/Pedido") //asigna una url un metodo o una clase que contiene metodos
@CrossOrigin //permite solicitudes desde otros orígenes (dominios) distintos al del servidor
public class PedidoController {
    @Autowired
    private PedidoServiceImp service;

    @GetMapping
    public ResponseEntity<?> read(){
        if(service.read().isEmpty()){
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(service.read());
        }
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Pedido pedido){
        service.create(pedido);
            return ResponseEntity.ok("Se guardo con exito");
    }

    @PutMapping
    public ResponseEntity<?> update(@RequestBody Pedido pedido){
        service.update(pedido);
        return ResponseEntity.ok("Edicion exitosa");
    }

    @DeleteMapping("/{idPedido}")
    public ResponseEntity<?> delete(@PathVariable Integer idPedido){
        service.delete(idPedido);
            return ResponseEntity.ok("Eliminacion exitosa");
    }

    @GetMapping("/{idPedido}")
    public ResponseEntity<?> find(@PathVariable Integer idPedido){
        return ResponseEntity.ok(service.find(idPedido));
    }

    @GetMapping("/buscarPorMonto")
    public ResponseEntity<?> buscarPorMonto(@RequestParam Integer monto){
        return ResponseEntity.ok(service.listByMonto(monto));
    }
}

