package ferreteria.service;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import ferreteria.data.Datos;
import ferreteria.model.*;

public class ReporteService {
    private final CatalogoService catalogo;
    private final ValidacionService validacion;
    private final VentaService ventas;

    public ReporteService(CatalogoService catalogo, ValidacionService validacion, VentaService ventas) {
        this.catalogo = catalogo;
        this.validacion = validacion;
        this.ventas = ventas;
    }

    // Ejercicio 13: Nombres de productos cuyo stock final quedó por debajo del mínimo.
    // Usa los ejercicios: 3, 12
    public List<String> porReponer(int minimo) {
        // TODO ejercicio 13
        throw new UnsupportedOperationException("falta el ejercicio 13");
    }

    // Ejercicio 14: Con reduce, suma los comprobantes. Redondea a 2 decimales.
    // Usa los ejercicios: 10
    public double totalDelDia() {
        // TODO ejercicio 14
        throw new UnsupportedOperationException("falta el ejercicio 14");
    }

    // Ejercicio 15: Agrupa los comprobantes por cliente y suma (TreeMap).
    // Usa los ejercicios: 10
    public Map<String, Double> comprasPorCliente() {
        // TODO ejercicio 15
        throw new UnsupportedOperationException("falta el ejercicio 15");
    }

    // Ejercicio 16: Cliente que más compró.
    // Usa los ejercicios: 15
    public Optional<String> mejorCliente() {
        // TODO ejercicio 16
        throw new UnsupportedOperationException("falta el ejercicio 16");
    }

    // Ejercicio 17: Los k productos con más unidades vendidas.
    // Usa los ejercicios: 3, 11
    public List<String> topProductos(int k) {
        // TODO ejercicio 17
        throw new UnsupportedOperationException("falta el ejercicio 17");
    }

    // Ejercicio 18: Envía por el canal un aviso por cada pedido rechazado, con sus motivos separados por comas.
    // Usa los ejercicios: 5, 6
    public void notificarRechazos(Consumer<String> canal) {
        // TODO ejercicio 18
        throw new UnsupportedOperationException("falta el ejercicio 18");
    }

    // Ejercicio 19: Reporte final: total, mejor cliente y productos por reponer (mínimo 20).
    // Usa los ejercicios: 13, 14, 16
    public String cierre() {
        // TODO ejercicio 19
        throw new UnsupportedOperationException("falta el ejercicio 19");
    }
}
