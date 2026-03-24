package com.mx.padrehijo.Service;

import java.util.List;

import com.mx.padrehijo.Dominio.Hijo;

public interface IHijoService {

    public void create(Hijo hijo);
    public void update(Hijo hijo);
    public List<Hijo> read();
    public void delete(Integer idHijo);
    public Hijo find(Integer idHijo);

}
