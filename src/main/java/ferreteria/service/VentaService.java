package ferreteria.service;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import ferreteria.data.Datos;
import ferreteria.model.*;

public class VentaService {
    private final CatalogoService catalogo;
    private final ValidacionService validacion;
    private final PrecioService precios;

    public VentaService(CatalogoService catalogo, ValidacionService validacion, PrecioService precios) {
        this.catalogo = catalogo;
        this.validacion = validacion;
        this.precios = precios;
    }

    // Ejercicio 10: Emite comprobantes solo para los pedidos válidos.
    // Usa los ejercicios: 6, 9
    public List<Comprobante> facturar() {
        // TODO ejercicio 10
        throw new UnsupportedOperationException("falta el ejercicio 10");
    }

    // Ejercicio 11: Con flatMap, suma las unidades vendidas por código (TreeMap).
    // Usa los ejercicios: 6
    public Map<String, Integer> unidadesVendidas() {
        // TODO ejercicio 11
        throw new UnsupportedOperationException("falta el ejercicio 11");
    }

    // Ejercicio 12: Resta lo vendido al stock inicial (TreeMap).
    // Usa los ejercicios: 2, 11
    public Map<String, Integer> stockFinal() {
        // TODO ejercicio 12
        throw new UnsupportedOperationException("falta el ejercicio 12");
    }
}
