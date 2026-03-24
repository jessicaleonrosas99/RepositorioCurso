package com.mx.padrehijo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.mx.padrehijo.Dominio.Hijo;
import com.mx.padrehijo.Repository.IHijoRepository;

@Service
public class HijoServiceImp implements IHijoService{

    @Autowired
    private IHijoRepository repository;

    @Override
    public void create(Hijo hijo) {
        repository.save(hijo);
    }

    @Override
    public void update(Hijo hijo) {
        repository.save(hijo);
    }

    @Override
    public List<Hijo> read() {
        return repository.findAll(Sort.by(Direction.ASC, "nombre"));
    }

    @Override
    public void delete(Integer idHijo) {
        repository.deleteById(idHijo);
    }

    @Override
    public Hijo find(Integer idHijo) {
        return repository.findById(idHijo).orElse(null);
    }

    public List<Hijo> listByHobbie(String hobbie){
        return repository.findByHobbie(hobbie);
    }

    

}
