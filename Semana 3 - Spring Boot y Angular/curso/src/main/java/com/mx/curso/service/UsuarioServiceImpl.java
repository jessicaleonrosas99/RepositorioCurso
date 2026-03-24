package com.mx.curso.service;

import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.curso.dominio.Usuario;
import com.mx.curso.repository.IUsuarioRepository;

@Service
public class UsuarioServiceImpl implements IUsuarioService {

    @Autowired
    private IUsuarioRepository repo;

    @Override
    public String guardar(Usuario usuario) {
        
        // Busca en la bd si ya existe un usuario con el mismo nombre y apellido
        Optional<Usuario> existente = repo.findByNombreAndApp(usuario.getNombre(),usuario.getApp());
    
        // Si el Optional tiene un valor significa que el usuario ya existe
        // isPresent() verifica si encontró un registro en la base de datos
        if (existente.isPresent()) {
            return "EL USUARIO YA EXISTE";
        }

        // Valida que el nombre solo contenga letras de la A a la Z
        //matches("[A-Za-z]+") es una expresion que permite solo letras
        if (!usuario.getNombre().matches("[A-Za-z]+")) {
            return "EL NOMBRE SOLO DEBE CONTENER LETRAS";
        }
        
        // Valida que el apellido paterno también tenga solo letras
        if (!usuario.getApp().matches("[A-Za-z]+")) {
            return "EL APELLIDO SOLO DEBE CONTENER LETRAS";
        }

        // Calcula la edad del usuario usando su fecha de nacimiento
        // Period.between calcula la diferencia entre dos fechas
        int edad = Period.between(
            usuario.getFechaNacimiento()
            .toInstant() // convierte Date a Instant(fecha universal)
            .atZone(ZoneId.systemDefault()) //le asigna la zona horaria de mi sistema
            .toLocalDate(), //lo convierte a LocalDate
            LocalDate.now() // fecha actual
        ).getYears(); // obtiene los años de diferencia

            // Verifica que el usuario sea mayor de 18 años
            if (edad<18) {
                return "EL USUARIO DEBE SER MAYOR DE 18";
            }
            
            // Genera el correo automáticamente con el formato:
            // nombre.apellido@enucom.com.mx
            String correo = usuario.getNombre().toLowerCase()+"."+usuario.getApp().toLowerCase()+
            "@enucom.com.mx";

            // Guarda el correo generado en el objeto usuario
            usuario.setCorreo(correo);
            // Guarda la fecha actual como fecha de creación del registro
            usuario.setFechaCreacion(new Date());
            // Guarda el usuario en la base de datos
            repo.save(usuario);
            // Mensaje que se devuelve si todo salió bien
            return "USUARIO REGISTRADO";
    }

    @Override
    public List<Usuario> listar() {
        return repo.findAll();
    }

    @Override
    public Usuario buscar(Integer id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public void eliminar(Integer id) {
        repo.deleteById(id);
    }

    @Override
    public String editar(Usuario usuario) {
       repo.save(usuario); // actualiza el usuario en la BD
       return "USUARIO ACTUALIZADO";
    }

}
