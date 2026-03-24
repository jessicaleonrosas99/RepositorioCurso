package com.example.clientepedido.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.example.clientepedido.Dominio.Cliente;
import com.example.clientepedido.Repository.IClienteRepository;

@Service
public class ClienteServiceImp implements IClienteService{

    @Autowired
    private IClienteRepository repository;

    @Override
    public void create(Cliente cliente) {
        repository.save(cliente);
    }

    @Override
    public void update(Cliente cliente) {
        repository.save(cliente);
    }

    @Override
    public List<Cliente> read() {
       return repository.findAll(Sort.by(Direction.ASC, "idCliente"));
    }

    @Override
    public void delete(Integer idCliente) {
        repository.deleteById(idCliente);
    }

    @Override
    public Cliente find(Integer idCliente) {
       return repository.findById(idCliente).orElse(null);
    }

    public boolean existeCliente(String nombre,String ciudad){
        return repository.existsByNombreAndCiudadIgnoreCase(nombre, ciudad);
    }

    public Cliente findClienteByNombre(String nombre){
        return repository.findByNombre(nombre);
    }

}
