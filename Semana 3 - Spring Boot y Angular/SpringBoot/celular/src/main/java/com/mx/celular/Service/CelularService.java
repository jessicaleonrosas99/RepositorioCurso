package com.mx.celular.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.stereotype.Service;

import com.mx.celular.Dominio.Celular;
import com.mx.celular.Repository.ICelularRepository;

@Service
public class CelularService {

    @Autowired 
    private ICelularRepository repository; 
    
    public void create(Celular celular){
        repository.save(celular);
    }

    public void update(Celular celular){
        repository.save(celular);
    }

    public List<Celular> read(){
        return repository.findAll(Sort.by(Direction.ASC,"precio"));
    }
    
    public void delete(Integer idCelular){
        repository.deleteById(idCelular);
    }

    public Celular find(Integer idCelular){
        return repository.findById(idCelular).orElse(null);
    }

    public boolean existCelular(String marca, String modelo){
        return repository.existsByMarcaAndModeloIgnoreCase(marca, modelo);
    }

    public void aplicarDescuento(Integer pDescuento){
        if(pDescuento <0 || pDescuento > 100){
            throw new IllegalArgumentException("El descuento debe estar entre el 0 y 100");
        }
        repository.aplicarDescuento(pDescuento);
    }
}
