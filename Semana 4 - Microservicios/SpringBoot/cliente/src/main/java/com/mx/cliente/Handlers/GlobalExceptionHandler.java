package com.mx.cliente.Handlers;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.mx.cliente.DTOs.ErrorResponse;
import com.mx.cliente.Exceptions.BusinessException;

import jakarta.validation.ConstraintViolationException;

@ControllerAdvice //controlador global de excepciones, interceptar errres en cualquier controlador
public class GlobalExceptionHandler {
    //formato de fecha estandar para los errores
    private static final DateTimeFormatter DATE_FORMATER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /*capturar errores de validacion de espring (@Valid @RequestBodyy
    ocurre cuando un json no cumple con las reglas del DTO(@NotBlanck) */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex){
    Map<String, String>errors = new HashMap<>();

    ex.getBindingResult().getAllErrors().forEach(error ->{
        String errorName = ((FieldError) error).getField();
        String errorMessage = error.getDefaultMessage();
        errors.put(errorName, errorMessage);
    });

    ErrorResponse errorResponse = ErrorResponse.builder()
    .timestamp(LocalDateTime.now().format(DATE_FORMATER))
    .status(HttpStatus.BAD_REQUEST.value())
    .message("Error de validacion en los campos")
    .errors(errors)
    .build();
    return ResponseEntity.badRequest().body(errorResponse);
    }

    //manejar la excepcion personalizada de la logica de negocios
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException ex){

        ErrorResponse errorResponse = ErrorResponse.builder()
            .timestamp(LocalDateTime.now().format(DATE_FORMATER))
            .status(HttpStatus.BAD_REQUEST.value())
            .message(ex.getMessage())
            .build();
        return ResponseEntity.badRequest().body(errorResponse);
    }

    //manejo de error cuando el JSON no este bien formato(falta de una llave, una coma)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException ex){

        ErrorResponse errorResponse = ErrorResponse.builder()
        .timestamp(LocalDateTime.now().format(DATE_FORMATER))
        .status(HttpStatus.BAD_REQUEST.value())
        .message("Error en el formato de peticion")
        .errors(Map.of("error", "El cuerpo de la peticion no es valido"))
        .build();
        return ResponseEntity.badRequest().body(errorResponse);

    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex){

        ex.printStackTrace();

        ErrorResponse errorResponse = ErrorResponse.builder()
        .timestamp(LocalDateTime.now().format(DATE_FORMATER))
        .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
        .message("Error interno del servidor")
        .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }

    /*capturar violaciones de restricciones de parametros directos @PathVariable o RequestParam */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstrainViolationExceptionEntityResponseEntity(ConstraintViolationException ex){
        Map<String, String> errors = new HashMap<>();

        ex.getConstraintViolations().forEach(violation ->{
            String errorName = extractFieldName(violation.getPropertyPath().toString());
            String errorMessage = violation.getMessage();
            errors.put(errorName, errorMessage);
        });

        ErrorResponse errorResponse = ErrorResponse.builder()
        .timestamp(LocalDateTime.now().format(DATE_FORMATER))
        .status(HttpStatus.BAD_REQUEST.value())
        .message("Error de validacion de parametros")
        .errors(errors)
        .build();
        return ResponseEntity.badRequest().body(errorResponse);
    }
        private String extractFieldName(String propertyPath){
            if (propertyPath.contains(".")) {
                return propertyPath.substring(propertyPath.lastIndexOf(".")+1);
            }
            return propertyPath;
    }
}

