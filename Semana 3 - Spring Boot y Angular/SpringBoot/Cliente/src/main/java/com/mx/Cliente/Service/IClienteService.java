package com.mx.Cliente.Service;

import java.util.List;

import com.mx.Cliente.Dominio.Cliente;

public interface IClienteService {

    public void create(Cliente cliente);
    public List<Cliente> read();
    public void update(Cliente cliente);
    public void delete(Cliente cliente);
    public Cliente find(Cliente cliente);
}
