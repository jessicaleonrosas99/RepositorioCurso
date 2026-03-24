package com.mx.producto.Exceptions;

public class BusinessException extends RuntimeException{
    public BusinessException(String message){
        super(message);
    }
    //excepcion personalizada para errores de reglas de negocio
}
