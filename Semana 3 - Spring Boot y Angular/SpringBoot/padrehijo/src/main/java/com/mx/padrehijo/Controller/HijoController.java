package com.mx.padrehijo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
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

import com.mx.padrehijo.Dominio.Hijo;
import com.mx.padrehijo.Service.HijoServiceImp;

@RestController
@RequestMapping(path = "api/Hijo")
@CrossOrigin
public class HijoController {
    @Autowired
    private HijoServiceImp service;

    @GetMapping
    public ResponseEntity<?> read(){
        if(service.read().isEmpty()){
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(service.read());
        }
    }

@PostMapping
public ResponseEntity<?> create(@RequestBody Hijo hijo){
    service.create(hijo);
    return ResponseEntity.ok("Se guardo con exito");
}

@PutMapping
public ResponseEntity<?> update(@RequestBody Hijo hijo){
    service.update(hijo);
    return ResponseEntity.ok("Edicion exitosa");
}

@DeleteMapping("/{idHijo}")
public ResponseEntity<?> delete(@PathVariable Integer idHijo){
    service.delete(idHijo);
    return ResponseEntity.ok("Eliminacion exitosa");
}

@GetMapping("/{idHijo}")
public ResponseEntity<?> find(@PathVariable Integer idHijo){
    return ResponseEntity.ok(service.find(idHijo));
}

@GetMapping("buscarPorHobbie")
public ResponseEntity<?> buscarPorHobbie(@RequestParam String hobbie){
    return ResponseEntity.ok(service.listByHobbie(hobbie));
}
}
