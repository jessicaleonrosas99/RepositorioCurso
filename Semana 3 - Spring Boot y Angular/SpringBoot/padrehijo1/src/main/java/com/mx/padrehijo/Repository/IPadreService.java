package com.mx.padrehijo.Repository;

import java.util.List;

import com.mx.padrehijo.Dominio.Hijo;
import com.mx.padrehijo.Dominio.Padre;

public interface IPadreService {

    public void create(Padre padre);
    public void update(Padre padre);
    public List<Hijo> read();
    public void delete(Integer idHijo);
    public Hijo find(Integer idHijo);
}
