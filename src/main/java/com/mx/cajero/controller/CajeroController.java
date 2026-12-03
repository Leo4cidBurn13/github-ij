package com.mx.cajero.controller;

import com.mx.cajero.dto.RetiroRequest;
import com.mx.cajero.dto.RetiroResponse;
import com.mx.cajero.entidad.Denominacion;
import com.mx.cajero.repositorio.DenominacionRepository;
import com.mx.cajero.service.CajeroService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/cajero")
public class CajeroController {

    private final CajeroService service;
    private final DenominacionRepository repository;

    public CajeroController(CajeroService service, DenominacionRepository repository) {
        this.service = service;
        this.repository = repository;
    }

    @PostMapping("/retirar")
    public ResponseEntity<RetiroResponse> retirar(@Valid @RequestBody RetiroRequest request) {
        return ResponseEntity.ok(service.retirar(request.getMonto()));
    }

    @GetMapping("/saldo")
    public ResponseEntity<Map<String, BigDecimal>> saldo() {
        return ResponseEntity.ok(Map.of("saldoTotal", service.calcularSaldoTotal()));
    }

    @GetMapping("/inventario")
    public ResponseEntity<List<Denominacion>> inventario() {
        return ResponseEntity.ok(repository.findAllByOrderByValorDesc());
    }
}
