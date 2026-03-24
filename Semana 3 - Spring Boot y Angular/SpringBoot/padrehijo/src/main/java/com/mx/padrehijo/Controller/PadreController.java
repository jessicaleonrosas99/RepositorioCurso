package com.mx.padrehijo.Controller;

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
import org.springframework.web.bind.annotation.RestController;

import com.mx.padrehijo.Dominio.Padre;
import com.mx.padrehijo.Service.PadreServiceImp;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("api/Padre")
@CrossOrigin
public class PadreController {

    @Autowired
    private PadreServiceImp service;

    @GetMapping("listar")
    public ResponseEntity<List<Padre>> read() {
        if (service.read().isEmpty()) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
        } else {
            return ResponseEntity.ok(service.read());
        }
        // ResponseEntity es una clase de spring que me permite modificar el codigo y el
        // cuerpo de la respuesta http
    }

    @PostMapping("guardar")
    public ResponseEntity<String> create(@RequestBody Padre padre) {
        boolean encontrado = service.existePadre(padre.getNombre(), padre.getApellido());
        if (encontrado) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("El padre " + padre.getNombre() + " " + padre.getApellido() + " ya esta registrado");
        } else {
            service.create(padre);
            return ResponseEntity.status(HttpStatus.CREATED).body("El padre se registro con exito");
        }
    }

    @PutMapping("editar")
    public ResponseEntity<String> update(@RequestBody Padre padre){
        Padre encontrado = service.find(padre.getIdPadre());
        if (encontrado !=null) {
            service.update(padre);
            return ResponseEntity.ok("Edicion exitosa");
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El registro que intenta editar no existe");
        }
    }
    
    @DeleteMapping("eliminar/{idPadre}")
    public ResponseEntity<String> delete(@PathVariable Integer idPadre){
        Padre encontrado = service.find(idPadre);
        if(encontrado == null){
            return ResponseEntity.status(HttpStatus.CONFLICT).body("El id que desea eliminar no existe");
        }else{
            service.delete(idPadre);
            return ResponseEntity.ok("Eliminacion exitosa");
        }
    }

    @GetMapping("buscar/{idPadre}")
    public ResponseEntity<Object> find(@PathVariable Integer idPadre){
        if (service.find(idPadre) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("El registro no existe");
        }else{
            return ResponseEntity.ok(service.find(idPadre));
        }
    }

    @PostMapping("buscarPorNombre")
    public ResponseEntity<Object> findByNombre(@RequestParam String nombre){

        return ResponseEntity.ok(service.findPadreByNombre(nombre));
    }
    
}
    
