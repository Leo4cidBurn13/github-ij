package com.mx.cajero.dto;

import lombok.Data;

import java.math.BigDecimal;


public class DetalleRetiro {
    private String tipo;
    private BigDecimal denominacion;
    private Integer cantidad;
    private BigDecimal subtotal;

    public DetalleRetiro(String tipo, BigDecimal denominacion, Integer cantidad) {
        this.tipo = tipo;
        this.denominacion = denominacion;
        this.cantidad = cantidad;
        this.subtotal = denominacion.multiply(BigDecimal.valueOf(cantidad));
    }

    public String getTipo() {
        return tipo;
    }
    public BigDecimal getDenominacion() {
        return denominacion;
    }
    public Integer getCantidad() {
        return cantidad;
    }
    public BigDecimal getSubtotal() {
        return subtotal;
    }
}
