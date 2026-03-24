package com.example.clientepedido.Service;

import java.util.List;

import com.example.clientepedido.Dominio.Pedido;

public interface IPedidoService {

    public void create(Pedido pedido);
    public void update(Pedido pedido);
    public List<Pedido> read();
    public void delete(Integer idPedido);
    public Pedido find(Integer idPedido);
}
