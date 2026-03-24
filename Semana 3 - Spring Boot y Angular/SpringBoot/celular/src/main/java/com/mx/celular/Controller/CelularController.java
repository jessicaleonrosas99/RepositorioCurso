package com.mx.celular.Controller;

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

import com.mx.celular.Dominio.Celular;
import com.mx.celular.Service.CelularService;

@RestController
@RequestMapping("/api/celu")
@CrossOrigin
public class CelularController {

    @Autowired
    private CelularService service;

    @GetMapping
    public ResponseEntity<?> ListCelular(){
        if (service.read().isEmpty()) {
            return ResponseEntity.noContent().build();
        }else{
            return ResponseEntity.ok(service.read());
        }
    }

    @PostMapping
    public ResponseEntity<?> saveCelular(@RequestBody Celular celular){
        boolean encontrado = service.existCelular(celular.getMarca(),celular.getModelo());
        if (encontrado) {
            return ResponseEntity.badRequest()
                .body("El celular" + celular.getMarca() + " "+ celular.getModelo() + " ya esta registrado");
        }else{
            service.create(celular);
            return ResponseEntity.status(HttpStatus.CREATED)
            .body("El celular "+ celular.getMarca()+ " "+ celular.getModelo() + "se registro con exito");
        }
    }

    @PutMapping
    public ResponseEntity<?> updateCelEntity(@RequestBody Celular celular){
        service.update(celular);
        return ResponseEntity.ok("El celular se edito con exito");
    }

    @GetMapping("/{idCelular}")
    public ResponseEntity<?> findCEntity(@PathVariable Integer idCelular){
        return ResponseEntity.ok(service.find(idCelular));
    }

    @DeleteMapping("/{idCelular}")
    public ResponseEntity deleteCelEntity(@PathVariable Integer idCelular){
        service.delete(idCelular);
        return ResponseEntity.ok("Eliminacion exitosa");
    }

    @PostMapping("/aplicarDescuento")
    public ResponseEntity<?> aplicarDescuento(@RequestParam Integer pDescuento){
        try{
            service.aplicarDescuento(pDescuento);
            return ResponseEntity.ok("Descuento del " + pDescuento + "% aplicado exitosamente");
        }catch(Exception e){
            return ResponseEntity.badRequest().body("Error al aplicar el descuento" + e.getMessage());
        }
    }
}
