package com.mx.padrehijo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.mx.padrehijo.Dominio.Padre;
import com.mx.padrehijo.Repository.IPadreRepository;

@Service
public class PadreServiceImp implements IPadreService{

    @Autowired
    private IPadreRepository repository;

    @Override
    public void create(Padre padre) {
        repository.save(padre);
    }

    @Override
    public void update(Padre padre) {
       repository.save(padre);
    }

    @Override
    public List<Padre> read() {
       return  repository.findAll(Sort.by(Direction.ASC, "idPadre"));
    }

    @Override
    public void delete(Integer idPadre) {
       repository.deleteById(idPadre);
    }

    @Override
    public Padre find(Integer idPadre) {
       return repository.findById(idPadre).orElse(null);
    }

    public boolean existePadre(String nombre, String apellido){
        return repository.existsByNombreAndApellidoIgnoreCase(nombre, apellido);
    }

    public Padre findPadreByNombre(String nombre){
        return repository.findByNombre(nombre);
    }

}
