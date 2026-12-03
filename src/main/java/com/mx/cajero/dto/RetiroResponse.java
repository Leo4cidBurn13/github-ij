package com.mx.cajero.dto;

import java.math.BigDecimal;
import java.util.List;

public class RetiroResponse {
    private BigDecimal montoSolicitado;
    private BigDecimal montoEntregado;
    private BigDecimal saldoRestante;
    private List<DetalleRetiro> desglose;

    public RetiroResponse(BigDecimal montoSolicitado, BigDecimal montoEntregado,
                          BigDecimal saldoRestante, List<DetalleRetiro> desglose) {
        this.montoSolicitado = montoSolicitado;
        this.montoEntregado = montoEntregado;
        this.saldoRestante = saldoRestante;
        this.desglose = desglose;
    }

    public BigDecimal getMontoSolicitado() {
        return montoSolicitado;
    }
    public BigDecimal getMontoEntregado() {
        return montoEntregado;
    }
    public BigDecimal getSaldoRestante() {
        return saldoRestante;
    }
    public List<DetalleRetiro> getDesglose() {
        return desglose;
    }
}