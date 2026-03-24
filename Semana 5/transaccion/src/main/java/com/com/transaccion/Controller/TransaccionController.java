package com.com.transaccion.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.com.transaccion.DTO.TransaccionRequest;
import com.com.transaccion.Sha.ShaUtil;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/transaccion")
public class TransaccionController {

    @PostMapping
public ResponseEntity<?> procesar(@RequestBody TransaccionRequest request) {
    System.out.println("ENTRO AL CONTROLLER");
    return ResponseEntity.ok("FUNCIONA");
}
}
