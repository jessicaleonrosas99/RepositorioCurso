package com.mx.Computadora.Service;

import java.util.List;

import com.mx.Computadora.Dominio.Computadora;

public interface IComputadoraService {

    public void create(Computadora computadora);
    public List<Computadora> read();
    public void update(Computadora computadora);
    public void delete(Computadora computadora);
    public Computadora find(Computadora computadora);

}
