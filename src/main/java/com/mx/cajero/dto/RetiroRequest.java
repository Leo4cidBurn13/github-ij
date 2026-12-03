package com.mx.cajero.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class RetiroRequest {

    @NotNull(message = "El monto es obligatorio")
    @DecimalMin(value = "0.50", message = "El monto mínimo de retiro es 0.50")
    private BigDecimal monto;

    public BigDecimal getMonto() {
        return monto;
    }
    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }
}
