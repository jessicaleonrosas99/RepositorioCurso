package com.mx.producto.Controller;

import java.util.List;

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

import com.mx.producto.DTOs.productoRequest;
import com.mx.producto.DTOs.productoResponse;
import com.mx.producto.Entity.Producto;
import com.mx.producto.Service.ProductoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(path = "/Producto")
@CrossOrigin
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service){
        this.service = service;
    }

    // CREAR PRODUCTO
    @PostMapping
    public ResponseEntity<productoResponse> create(@Valid @RequestBody productoRequest request){
        //@Valid activa las reglas de validacion del DTO productoRequest
        productoResponse response = service.createProducto(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // LISTAR TODOS LOS PRODUCTOS
    @GetMapping
    public ResponseEntity<List<productoResponse>> read(){
        List<productoResponse> productos = service.readProductos();
        return ResponseEntity.ok(productos);
    }

    // BUSCAR PRODUCTO POR ID
    @GetMapping("/{id}")
    public ResponseEntity<productoResponse> find(@PathVariable Integer id) {
        productoResponse response = service.findProducto(id);
        return ResponseEntity.ok(response);
    }

    // ACTUALIZAR PRODUCTO
    @PutMapping("/{id}")
    public ResponseEntity<productoResponse> update(@PathVariable Integer id,
                                                    @Valid @RequestBody productoRequest request){
        productoResponse response = service.updateProducto(id, request);
        return ResponseEntity.ok(response);
    }

    // ELIMINAR PRODUCTO
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Integer id){
        service.deleteProducto(id);
        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }

    // ProductoController
    @GetMapping("/detalle/{id}") //es el que Pedidos va a consumir con RestTemplate
    public ResponseEntity<Producto> getProducto(@PathVariable Integer id) {
        Producto producto = service.getProductoEntityById(id);
        return ResponseEntity.ok(producto);
    }
}