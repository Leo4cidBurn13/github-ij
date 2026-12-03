package com.mx.cajero.config;

import com.mx.cajero.entidad.Denominacion;
import com.mx.cajero.repositorio.DenominacionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DatosInicio implements CommandLineRunner {

    private final DenominacionRepository repository;

    public DatosInicio(DenominacionRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        if (repository.count() > 0) return; // evitar duplicados al reiniciar

        repository.save(new Denominacion("Billete", new BigDecimal("1000"), 2));
        repository.save(new Denominacion("Billete", new BigDecimal("500"), 5));
        repository.save(new Denominacion("Billete", new BigDecimal("200"), 10));
        repository.save(new Denominacion("Billete", new BigDecimal("100"), 20));
        repository.save(new Denominacion("Billete", new BigDecimal("50"), 30));
        repository.save(new Denominacion("Billete", new BigDecimal("20"), 40));
        repository.save(new Denominacion("Moneda", new BigDecimal("10"), 50));
        repository.save(new Denominacion("Moneda", new BigDecimal("5"), 100));
        repository.save(new Denominacion("Moneda", new BigDecimal("2"), 200));
        repository.save(new Denominacion("Moneda", new BigDecimal("1"), 300));
        repository.save(new Denominacion("Moneda", new BigDecimal("0.50"), 100));
        repository.save(new Denominacion("Moneda", new BigDecimal("0.10"), 10));

        System.out.println("Cajero inicializado con $12,550.00");
    }
}
