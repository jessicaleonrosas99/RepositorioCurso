package com.mx.Cliente.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mx.Cliente.Dominio.Cliente;

@Repository //Indica que esta clase es un repositorio y contiene configuración que puede ayudar a configurar otra clase
//se define como un bean y pasa a ser gestionado por el contenedor de beans de Spring y que despues pueda ser inyectado
//en otra clase que necesite de su configuracion(metodos)
public interface IClienteRepository extends CrudRepository<Cliente,Integer>{ //nos da la herramienta para modificar la bd

    //a este paquete se le conoce como capa de acceso a datos
    


}
