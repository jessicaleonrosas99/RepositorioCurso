package com.mx.producto.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.mx.producto.DTOs.productoRequest;
import com.mx.producto.DTOs.productoResponse;
import com.mx.producto.Entity.Producto;
import com.mx.producto.Exceptions.BusinessException;
import com.mx.producto.Repository.ProductoRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor // genera el constructor para la inyección de dependencias
public class ProductoService {

    private final ProductoRepository productoRepository;

    @Transactional // asegura que la operación sea atómica
    public productoResponse createProducto(productoRequest request){

        // Validar si ya existe un producto con el mismo nombre
        if (productoRepository.existsByNombre(request.getNombre())) {
            throw new BusinessException("El producto ya existe");
        }

        // mapeo manual del DTO a la entidad
        Producto producto = new Producto();
        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setCategoria(request.getCategoria());

        Producto productoGuardado = productoRepository.save(producto);

        // retornamos el DTO de respuesta
        return mapToResponse(productoGuardado);
    }

    // método para obtener todos los productos
    @Transactional
    public List<productoResponse> readProductos(){
        return productoRepository.findAll()
        .stream() // flujo de datos
        .map(this::mapToResponse) // transforma cada entidad a ProductoResponse
        .collect(Collectors.toList());
    }

    // buscar producto por id
    @Transactional
    public productoResponse findProducto(Integer id){
        Producto producto = productoRepository.findById(id)
        .orElseThrow(() -> new BusinessException("Producto no encontrado por el id: " + id));

        return mapToResponse(producto);
    }

    // actualizar producto
    @Transactional
    public productoResponse updateProducto(Integer id, productoRequest request){

        // verificar si existe por id
        Producto producto = productoRepository.findById(id)
        .orElseThrow(() -> new BusinessException("Producto no encontrado por el id: " + id));

        // validar nombre duplicado (opcional, depende de tu lógica)
        if (!producto.getNombre().equals(request.getNombre()) &&
            productoRepository.existsByNombre(request.getNombre())) {
            throw new BusinessException("El producto ya existe con ese nombre");
        }

        // actualizar datos
        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setPrecio(request.getPrecio());
        producto.setStock(request.getStock());
        producto.setCategoria(request.getCategoria());

        Producto actualizado = productoRepository.save(producto);

        return mapToResponse(actualizado);
    }

    /* 
    usando data jpa, si realizamos delete, hibernate puede interceptarlo si usamos
    anotaciones como @SQLDelete y convertirlo en un UPDATE para manejar borrado lógico
    */

    @Transactional
    public void deleteProducto(Integer id){
        if (!productoRepository.existsById(id)) {
            throw new BusinessException("Producto no encontrado con id: " + id);
        }

        productoRepository.deleteById(id);
    }

    /* método auxiliar para convertir entidad a DTO */
    private productoResponse mapToResponse(Producto producto){
        return productoResponse.builder()
        .idProducto(producto.getIdProducto())
        .nombre(producto.getNombre())
        .descripcion(producto.getDescripcion())
        .precio(producto.getPrecio())
        .stock(producto.getStock())
        .categoria(producto.getCategoria())
        .build();
    }

    // ProductoService
    @Transactional
    public Producto getProductoEntityById(Integer id){ //getProductoEntityById(Integer id) devuelve la entidad Producto directamente
        return productoRepository.findById(id)
            .orElseThrow(() -> new BusinessException("Producto no encontrado por el id: " + id));
    }
}

