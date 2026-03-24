package com.mx.curso.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.curso.dominio.Rol;
import com.mx.curso.repository.IRolRepository;

@Service
public class RolServiceImpl implements IRolService{

    @Autowired
    private IRolRepository repo;

    @Override
    public String guardar(Rol rol) {
         // Busca en la base de datos si ya existe un rol con el mismo privilegio
        Optional<Rol> existente = repo.findByPrivilegio(rol.getPrivilegio());

        // Verifica si el Optional contiene un valor (si encontró un rol)
        if (existente.isPresent()) {
             // Si ya existe, no permite guardarlo y evita duplicados
            return "EL ROL YA EXISTE";
        }

        // Si no existe, guarda el nuevo rol en la base de datos
        repo.save(rol);

        return "ROL REGISTRADO";
    }   

    @Override
    public List<Rol> listar() {
        return repo.findAll();
    }

    @Override
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }

}
