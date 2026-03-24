package com.mx.cliente.Exceptions;

public class BusinessException extends RuntimeException{
    public BusinessException(String message){
        super(message);
        //pasamos el mensaje de la clase padre para que este disponible en un e.getmensagge
    }

    /*excepcion personalizada para errores de reglas de negocio
    hereda de RinTime exception, para que no sea obligatorio usar tryCatch a menos sea necesario */

}
