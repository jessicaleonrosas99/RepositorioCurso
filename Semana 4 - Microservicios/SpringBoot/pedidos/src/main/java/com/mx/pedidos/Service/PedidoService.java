package com.mx.pedidos.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Autowired;

import com.mx.pedidos.DTOs.DetallePedido;
import com.mx.pedidos.DTOs.PagoDTO;
import com.mx.pedidos.DTOs.PedidoRequest;
import com.mx.pedidos.DTOs.PedidoResponse;
import com.mx.pedidos.Entity.Pedido;
import com.mx.pedidos.Entity.estadoEnum;
import com.mx.pedidos.Exceptions.BusinessException;
import com.mx.pedidos.FeingConfig.PedidoFeignConfig;
import com.mx.pedidos.Repository.PedidoRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PedidoService {
    Pedido pedido = new Pedido();
    @Autowired
    private PedidoRepository repository;

    @Autowired
    private RestTemplate restTemplate;
    //busca un objeto de tipo RestTemplate que ya exista

    @Transactional
    public PedidoResponse createP(PedidoRequest request){
        pedido.setClienteId(request.getClienteId());
        pedido.setTotal(request.getTotal());
        pedido.setEstado(estadoEnum.valueOf(request.getEstado()));

        Pedido guardado = repository.save(pedido);
        return mapToResponse(guardado);

    }

    @Transactional
    public List<PedidoResponse> readP(){
        return repository.findAll()
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public PedidoResponse findP(Integer id){
        Pedido pedido = repository.findById(id)
            .orElseThrow(() -> new BusinessException("Pedido no encontrado con el id: " + id));
        return mapToResponse(pedido);
    }

    @Transactional
    public List<PedidoResponse> findByCliente(Integer clienteId){
        return repository.findByClienteId(clienteId)
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    @Transactional
    public PedidoResponse updateP(Integer id, PedidoRequest request){
        Pedido pedido = repository.findById(id)
        .orElseThrow(()-> new BusinessException("Pedido no encontrado con el id: "+ id));

        pedido.setClienteId(request.getClienteId());
        pedido.setTotal(request.getTotal());
        pedido.setEstado(estadoEnum.valueOf(request.getEstado()));

        Pedido actualizado = repository.save(pedido);
        return mapToResponse(actualizado);
    }

    public void deleteP(Integer id){
        if (!repository.existsById(id)) {
            throw new BusinessException("Pedido no encontrado con id: " + id);
        }
        repository.deleteById(id);
    }

    @Autowired
    private PedidoFeignConfig pedidoFC;
    public Map<String,Object> pagoDetalles(Integer pedidoId){
        Map<String,Object> detalles = new HashMap<>();

        if(!repository.existsById(pedidoId)){
            throw new BusinessException("Pedido no existente con el id: "+ pedidoId);
        }else{
           
            List<PagoDTO> pagos = pedidoFC.listarPedidos(pedidoId);
            if (pagos.isEmpty()) {
                detalles.put("mensaje Pagos", "No hay un pago disponible");
            }else{
                detalles.put("Pedido info", repository.findById(pedidoId));
                detalles.put("Informacion Pago: ",pagos);
            }
        }
        return detalles;
    }

/*maptoresponse */
private PedidoResponse mapToResponse (Pedido pedido){
    return PedidoResponse.builder()
    .idPedido(pedido.getIdPedido())
    .clienteId(pedido.getClienteId())
    .fechaPedido(pedido.getFecha_pedido())
    .total(pedido.getTotal())
    .estado(pedido.getEstado().name())
    .build();
}

public DetallePedido getDetallePedido(Integer idPedido) {
    Pedido pedido = repository.findById(idPedido)
        .orElseThrow(() -> new BusinessException("Pedido no encontrado"));

    DetallePedido detalle = new DetallePedido();
    detalle.setIdPedido(pedido.getIdPedido());
    detalle.setClienteId(pedido.getClienteId());
    detalle.setEstado(pedido.getEstado().name()); // si tu enum sigue siendo estadoEnum
    detalle.setProductoId(pedido.getProductoId()); // <- asigna el productoId

    // Llamada al microservicio Producto usando RestTemplate
    if (pedido.getProductoId() != null) {
        Object producto = restTemplate.getForObject(
            "http://localhost:8010/productos/" + pedido.getProductoId(),
            Object.class
        );
        detalle.setProducto(producto); // asigna el producto completo
    }

    return detalle;
}
}
