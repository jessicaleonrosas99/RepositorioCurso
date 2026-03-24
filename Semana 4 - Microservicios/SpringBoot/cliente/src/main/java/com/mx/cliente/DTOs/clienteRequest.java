package com.mx.cliente.DTOs;
/*DTO para la captura de datos de cliente 
esta clase se encargara de la validacion de entrada mediante anotaciones*/

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Builder //permitir construir objetos usando el patron del builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class clienteRequest {
    private Integer idCliente;
    @NotBlank(message ="El nombre es obligatorio") //no permite nulos, espacios en blanco o string vacios
    @Size(min=1,max=100, message = "El nombre solo puede contener letras")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "El nombre solo puede contener letras y espacios")
    private String nombre;
    @NotBlank(message = "El apellido es obligatorio")
    @Size(min=1,max=100, message= "El apellido no puede tener mas de 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "El apellido solo puede contener letras y espacios")
    private String apellido;
    @NotBlank(message = "El email es obligatorio")
    @Email(message= "Email no valido")
    private String email;
    @NotBlank(message= "El telefono es obligatorio")
    @Pattern (regexp = "\\d{10}", message = "El telefono debe contener 10 digitos")
    private String telefono;
    @NotBlank(message = "La calle es obligatoria")
    @Size(min =1,max=100, message="La calle no puede tener mas de 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "La calle solo puede contener letras y espacios")
    private String calle;
    @NotBlank(message = "La colonia es obligatoria")
    @Size(min =1,max=100, message="La colonia no puede contener mas de 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "La calle solo puede contener letras y espacios")
    private String colonia;
    @Size(min =1,max=100, message="El numero no puede contener mas de 20 caracteres")
    @Pattern(regexp = "\\d*", message = "El numero exterior solo puede contener letras y espacios")
    private String numero;
    //fecha de borrado(usualmente no recibe del cliente peero se escribe para el mapeo)
    private LocalDateTime deleteAt;
}
