package com.example.clientepedido.Service;

import java.util.List;

import com.example.clientepedido.Dominio.Cliente;

public interface IClienteService {

    public void create(Cliente cliente);
    public void update(Cliente cliente);
    public List<Cliente> read();
    public void delete(Integer idCliente);
    public Cliente find(Integer idCliente);
}
