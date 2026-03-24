package com.mx.pagos.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.mx.pagos.DTOs.PagoRequest;
import com.mx.pagos.DTOs.PagoResponse;
import com.mx.pagos.Entity.Pago;
import com.mx.pagos.Exceptions.BussinesException;
import com.mx.pagos.Repository.PagoRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PagoService {
    private final PagoRepository repository;

@Transactional
    public PagoResponse updatePago(Integer idPago, PagoRequest request){
        Pago pago = repository.findById(idPago)
            .orElseThrow(() -> new BussinesException("Error al editar con el ID: "+idPago));
        
        pago.setPedidoId(request.getPedidoId());
        pago.setMetodo(request.getMetodo());
        pago.setMonto(request.getMonto());
        pago.setEstado(request.getEstado());

        Pago editado = repository.save(pago);
        return mapToResponse(editado);
    }

    @Transactional
    public void deletePago(Integer idPago){
        if(!repository.existsById(idPago)){
            throw new BussinesException("Error al eliminar con el ID: "+idPago);
        }
        repository.deleteById(idPago);
    }

    //------------------METODOS PERSONALIZADOS-----------------------
    @Transactional
    public PagoResponse findPagoById(Integer idPago){

        Pago pago = repository.findById(idPago)
            .orElseThrow(() -> new BussinesException("Pago con encontrado por el ID: "+idPago));
        return mapToResponse(pago);
    }

    @Transactional
    public List<PagoResponse> findByPedidoId(Integer pedidoId){
        return repository.findByPedidoId(pedidoId)
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    //Metodo readPagos
    @Transactional
    public List<PagoResponse> readPagos(){
        return repository.findAll()
            .stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    }

    //Metodo createPago()
    @Transactional
    public PagoResponse createPago(PagoRequest request){
        Pago pago = new Pago();

        pago.setPedidoId(request.getPedidoId());
        pago.setMetodo(request.getMetodo());
        pago.setMonto(request.getMonto());
        pago.setEstado(request.getEstado());

        Pago guardado = repository.save(pago);

        return mapToResponse(guardado);
    }


    //maptoresponse
    private PagoResponse mapToResponse(Pago pago){
        return PagoResponse.builder()
        .pedidoId(pago.getPedidoId())
        .metodo(pago.getMetodo())
        .fechaPago(pago.getFechaPago())
        .monto(pago.getMonto())
        .estado(pago.getEstado())
        .build();

    }

}
