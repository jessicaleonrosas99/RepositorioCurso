package com.mx.Computadora.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.Computadora.Dominio.Computadora;
import com.mx.Computadora.Repository.IComputadoraRepository;

@Service //contiene configuraciones que permita la construccion de otras clases
public class ComputadoraImplementacion implements IComputadoraService {
    @Autowired //se instancia lo que se desea inyectar
    private IComputadoraRepository repository;

    @Override
    public void create(Computadora computadora) {
        repository.save(computadora);
    }

    @Override
    public List<Computadora> read() {
        return (List<Computadora>) repository.findAll();
    }

    @Override
    public void update(Computadora computadora) {
        repository.save(computadora);
    }

    @Override
    public void delete(Computadora computadora) {
        repository.delete(computadora);
    }

    @Override
    public Computadora find(Computadora computadora) {
        return repository.findById(computadora.getIdComputadora()).orElse(null);
    }

}
