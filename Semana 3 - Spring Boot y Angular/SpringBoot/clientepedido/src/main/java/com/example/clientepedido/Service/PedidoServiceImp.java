package com.example.clientepedido.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.example.clientepedido.Dominio.Pedido;
import com.example.clientepedido.Repository.IPedidoRepository;

@Service //se usa para marcar una clase como parte de la capa de servicio, donde se coloca la lógica de negocio
public class PedidoServiceImp implements IPedidoService{

    @Autowired
    private IPedidoRepository repository;
    //significa que Spring va a inyectar automáticamente el objeto del repositorio dentro de esa clase

    @Override
    public void create(Pedido pedido) {
        repository.save(pedido);
    }

    @Override
    public void update(Pedido pedido) {
        repository.save(pedido);
    }

    @Override
    public List<Pedido> read() {
        return repository.findAll(Sort.by(Direction.ASC,"clienteId.nombre")); //obtener todos los registros de la tabla Hijo ordenados por el campo id de forma ascendente
    }

    @Override
    public void delete(Integer idPedido) {
        repository.deleteById(idPedido);
    }

    @Override
    public Pedido find(Integer idPedido) {
        return repository.findById(idPedido).orElse(null);
    }
    //buscar un registro de la entidad Pedido por su ID

    public List<Pedido> listByMonto(Integer monto){
        return repository.findByMonto(monto);
    }

}
