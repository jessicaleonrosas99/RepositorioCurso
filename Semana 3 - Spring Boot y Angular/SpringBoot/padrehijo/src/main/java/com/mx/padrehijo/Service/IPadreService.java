package com.mx.padrehijo.Service;

import java.util.List;

import com.mx.padrehijo.Dominio.Padre;

public interface IPadreService {

    public void create(Padre padre);
    public void update(Padre padre);
    public List<Padre> read();
    public void delete(Integer idPadre);
    public Padre find(Integer idPadre);

}
