package com.mx.cajero.service;

import com.mx.cajero.dto.DetalleRetiro;
import com.mx.cajero.dto.RetiroResponse;
import com.mx.cajero.entidad.Denominacion;
import com.mx.cajero.repositorio.DenominacionRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class CajeroService {

    private final DenominacionRepository repository;

    public CajeroService(DenominacionRepository repository) {
        this.repository = repository;
    }


     //Calcula cuánto dinero total hay en el cajero.

    public BigDecimal calcularSaldoTotal() {
        return repository.findAll().stream()
                .map(d -> d.getValor().multiply(BigDecimal.valueOf(d.getCantidad())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }


      //Retira el monto solicitado y devuelve el desglose.


    @Transactional
    public RetiroResponse retirar(BigDecimal monto) {
        // Validación: múltiplo de 0.50
        BigDecimal resto = monto.remainder(new BigDecimal("0.10"));
        if (resto.compareTo(BigDecimal.ZERO) != 0) {
            throw new IllegalArgumentException(
                    "El monto debe ser múltiplo de 0.10 (moneda mínima disponible)");
        }

        if (monto.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El monto debe ser mayor a cero");
        }

        BigDecimal saldoTotal = calcularSaldoTotal();
        if (monto.compareTo(saldoTotal) > 0) {
            throw new IllegalArgumentException(
                    "Fondos insuficientes en el cajero. Disponible: $" + saldoTotal);
        }

        // Copia mutable del inventario ordenado de mayor a menor
        List<Denominacion> inventario = repository.findAllByOrderByValorDesc();
        int[] cantidades = inventario.stream()
                .mapToInt(Denominacion::getCantidad).toArray();

        int[] usadas = new int[inventario.size()];
        boolean exito = backtracking(inventario, cantidades, usadas, 0, monto);

        if (!exito) {
            throw new IllegalStateException(
                    "No es posible entregar el monto exacto con las denominaciones disponibles");
        }

        // Aplicar los cambios a la BD
        List<DetalleRetiro> desglose = new ArrayList<>();
        for (int i = 0; i < inventario.size(); i++) {
            if (usadas[i] > 0) {
                Denominacion d = inventario.get(i);
                d.setCantidad(d.getCantidad() - usadas[i]);
                repository.save(d);
                desglose.add(new DetalleRetiro(d.getTipo(), d.getValor(), usadas[i]));
            }
        }

        return new RetiroResponse(monto, monto, calcularSaldoTotal(), desglose);
    }


     //intenta usar la denominación actual en orden descendente.
     //Si al llegar al final (index == tamaño) el monto restante es 0 → éxito.

    private boolean backtracking(List<Denominacion> inv, int[] disponibles,
                                 int[] usadas, int index, BigDecimal restante) {
        if (restante.compareTo(BigDecimal.ZERO) == 0) return true;
        if (index >= inv.size()) return false;

        Denominacion d = inv.get(index);
        BigDecimal valor = d.getValor();

        // Máximo de billetes/monedas que puedo usar de esta denominación
        int maxUsar = Math.min(
                disponibles[index],
                restante.divide(valor, 0, java.math.RoundingMode.DOWN).intValue()
        );

        for (int usar = maxUsar; usar >= 0; usar--) {
            usadas[index] = usar;
            BigDecimal nuevoRestante = restante.subtract(valor.multiply(BigDecimal.valueOf(usar)));
            if (backtracking(inv, disponibles, usadas, index + 1, nuevoRestante)) {
                return true;
            }
        }
        usadas[index] = 0;
        return false;
    }
}
