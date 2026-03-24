package com.example.clientepedido.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.clientepedido.Dominio.Cliente;
import com.example.clientepedido.Service.ClienteServiceImp;

@RestController
@RequestMapping("api/Cliente")
@CrossOrigin
public class ClienteController {
    @Autowired
    private ClienteServiceImp service;

    @GetMapping("listar")
    public ResponseEntity<List<Cliente>> read() {
        if(service.read().isEmpty()){
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        }else{
            return ResponseEntity.ok(service.read());
        }
    }
    @PostMapping("guardar")
    public ResponseEntity<String> create(@RequestBody Cliente cliente){
        boolean encontrado = service.existeCliente(cliente.getNombre(),cliente.getCiudad());
        if(encontrado){
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body("El cliente " + cliente.getNombre() + " " + cliente.getCiudad() + "ya esta registrado");
        } else{
            service.create(cliente);
            return ResponseEntity.status(HttpStatus.CREATED).body("El cliente se registro con exito");
        }
    }
    @PutMapping("editar")
    public ResponseEntity<String> update(@RequestBody Cliente cliente){
        Cliente encontrado = service.find(cliente.getIdCliente());
        if(encontrado != null){
            service.update(cliente);
            return ResponseEntity.ok("Edicion exitosa");
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El registro que intenta editar no existe");
        }
    }
    @DeleteMapping("eliminar/{idCliente}")
    public ResponseEntity<String> delete(@PathVariable Integer idCliente){
        Cliente encontrado = service.find(idCliente);
        if (encontrado == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("El id que desea eliminar no existe");
        }else{
            service.delete(idCliente);
            return ResponseEntity.ok("Eliminacion exitosa");
        }
    }

    @GetMapping("buscar/{idCliente}")
    public ResponseEntity<Object> find(@PathVariable Integer idCliente){
        if(service.find(idCliente) == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El registro no existe");
        }else{
            return ResponseEntity.ok(service.find(idCliente));
        }
    }

    @PostMapping("buscarPorNombre")
        public ResponseEntity<Object> findByNombre(@RequestParam String nombre){

            return ResponseEntity.ok(service.findClienteByNombre(nombre));
        }
}
