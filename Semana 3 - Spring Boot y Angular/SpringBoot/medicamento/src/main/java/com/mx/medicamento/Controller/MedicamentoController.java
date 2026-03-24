package com.mx.medicamento.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mx.medicamento.Dominio.Medicamento;
import com.mx.medicamento.Service.MedicamentoService;

@RestController
@RequestMapping("/medicamentos")
public class MedicamentoController {

    @Autowired // Inyecta automáticamente el servicio que contiene la lógica de negocio
    private MedicamentoService service;

    @GetMapping
    public List<Medicamento> listar(){
        // Llama al método listar() del Service
        return service.listar();
    }

    @PutMapping("/incrementar/{id}/{cantidad}")
    public void incrementarStock(@PathVariable Integer id, @PathVariable Integer cantidad){ //@PathVariable obtiene los valores directamente de la URL
        // Llama al método del Service que ejecuta el procedimiento INCREMENTAR_STOCK
        service.incrementarStock(id, cantidad);
    }

    @PutMapping("/decrementar/{id}/{cantidad}")
    public void decrementarStock(@PathVariable Integer id, @PathVariable Integer cantidad){
        service.decrementarStock(id, cantidad);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id){
        // Llama al método del Service que ejecuta el procedimiento ELIMINAR_MEDICAMENTO
        service.eliminar(id);
    }

    @PutMapping("/descuento")
    public ResponseEntity<?> aplicarDescuento(
            // Se reciben los parámetros desde la URL
            @RequestParam String laboratorio,
            @RequestParam Integer pDescuento) {
        try {
            service.descuento(laboratorio, pDescuento); // Llama al método del Service que ejecuta el procedimiento DESCUENTO_MEDICAMENTO
            return ResponseEntity.ok("Descuento del " + pDescuento + "% aplicado al laboratorio " + laboratorio); // Retorna mensaje de éxito
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al aplicar el descuento: " + e.getMessage());
        }
    }
}