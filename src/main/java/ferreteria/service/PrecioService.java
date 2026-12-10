package ferreteria.service;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import ferreteria.data.Datos;
import ferreteria.model.*;

public class PrecioService {
    private final CatalogoService catalogo;

    public PrecioService(CatalogoService catalogo) {
        this.catalogo = catalogo;
    }

    // Ejercicio 7: Suma precio por cantidad de cada ítem de un pedido válido.
    // Usa los ejercicios: 3
    public double subtotal(Pedido pedido) {
        // TODO ejercicio 7
        throw new UnsupportedOperationException("falta el ejercicio 7");
    }

    // Ejercicio 8: Strategy: "constructora" 10 %, "frecuente" 5 %, el resto sin descuento.
    // Usa los ejercicios: -
    public double aplicarDescuento(Cliente cliente, double monto) {
        // TODO ejercicio 8
        throw new UnsupportedOperationException("falta el ejercicio 8");
    }

    // Ejercicio 9: Genera el comprobante: subtotal, descuento y luego IGV (18 %). Redondea a 2 decimales.
    // Usa los ejercicios: 7, 8
    public Comprobante emitir(Pedido pedido) {
        // TODO ejercicio 9
        throw new UnsupportedOperationException("falta el ejercicio 9");
    }
}
