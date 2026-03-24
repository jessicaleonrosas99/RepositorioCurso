package com.mx.producto.FeignConfig;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mx.producto.DTOs.ProductoDTO;

@FeignClient(name = "productos", url= "http://localhost:8016")
public interface ProductoFeignClient {

    @GetMapping("/Producto/{id}")
    public ProductoDTO obtenerProducto(@PathVariable Integer id);
}
