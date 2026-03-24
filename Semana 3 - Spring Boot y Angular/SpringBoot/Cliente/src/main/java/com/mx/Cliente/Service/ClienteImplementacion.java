package com.mx.Cliente.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.Cliente.Dominio.Cliente;
import com.mx.Cliente.Repository.IClienteRepository;

@Service //indica que esta clase contiene un flujo de configuraciones que me permitira la construccion de otras clases
//a este paquete se le conoce como capa de logica de negocios
public class ClienteImplementacion implements IClienteService{

    //inyectar el repositorio para usar las operaciones de la capa de acceso a datos y crear una logica para que pueda
    //modificar la base de datos
    @Autowired //seguido de la anotacion se instancia lo que se desea inyectar
    private IClienteRepository repository;

    @Override
    public void create(Cliente cliente) {
        repository.save(cliente);
    }

    @Override
    public List<Cliente> read() {
        return (List<Cliente>) repository.findAll();
    }
    @Override
    public void update(Cliente cliente) {
        repository.save(cliente);
    }

    @Override
    public void delete(Cliente cliente) {
        repository.delete(cliente);
    }

    @Override
    public Cliente find(Cliente cliente) {
        return repository.findById(cliente.getIdCliente()).orElse(null);
    }

}
