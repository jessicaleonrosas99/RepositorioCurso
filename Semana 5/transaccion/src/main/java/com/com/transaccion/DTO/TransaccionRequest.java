package com.com.transaccion.DTO;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class TransaccionRequest {
    @NotBlank(message = "La operación es obligatoria") //@NotBlank no permite vacío
    @Pattern(regexp = "^[a-zA-Z]+$", message = "Solo letras en operación") //@Pattern valida con expresiones regulares
    private String operacion;

    @NotBlank(message = "El importe es obligatorio")
    @Pattern(regexp = "^\\d+(\\.\\d{1,2})?$", message = "Formato de moneda inválido")
    private String importe;

    @NotBlank(message = "El cliente es obligatorio")
    @Pattern(regexp = "^[a-zA-Z]+$", message = "Solo letras en cliente")
    private String cliente;

    @NotBlank(message = "El SHA es obligatorio")
    private String sha;

    public TransaccionRequest() {
    }

    public TransaccionRequest(
            @NotBlank(message = "La operación es obligatoria") @Pattern(regexp = "^[a-zA-Z]+$", message = "Solo letras en operación") String operacion,
            @NotBlank(message = "El importe es obligatorio") @Pattern(regexp = "^\\d+(\\.\\d{1,2})?$", message = "Formato de moneda inválido") String importe,
            @NotBlank(message = "El cliente es obligatorio") @Pattern(regexp = "^[a-zA-Z]+$", message = "Solo letras en cliente") String cliente,
            @NotBlank(message = "El SHA es obligatorio") String sha) {
        this.operacion = operacion;
        this.importe = importe;
        this.cliente = cliente;
        this.sha = sha;
    }

    public String getOperacion() {
        return operacion;
    }

    public void setOperacion(String operacion) {
        this.operacion = operacion;
    }

    public String getImporte() {
        return importe;
    }

    public void setImporte(String importe) {
        this.importe = importe;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public String getSha() {
        return sha;
    }

    public void setSha(String sha) {
        this.sha = sha;
    }

    @Override
    public String toString() {
        return "TransaccionRequest [operacion=" + operacion + ", importe=" + importe + ", cliente=" + cliente + ", sha="
                + sha + "]";
    }

}
