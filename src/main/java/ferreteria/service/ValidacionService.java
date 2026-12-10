package ferreteria.service;

import java.util.*;
import java.util.function.*;

import ferreteria.model.*;

public class ValidacionService {
    private final CatalogoService catalogo;

    public ValidacionService(CatalogoService catalogo) {
        this.catalogo = catalogo;
    }

    // Ejercicio 4: Define en un LinkedHashMap las reglas "producto inexistente", "cantidad inválida" y "sin stock". Cada Predicate es true cuando el pedido CUMPLE.
    // Usa los ejercicios: 3
    public Map<String, Predicate<Pedido>> reglas() {
        // TODO ejercicio 4
        throw new UnsupportedOperationException("falta el ejercicio 5");
    }

    // Ejercicio 5: Devuelve los nombres de las reglas que el pedido incumple.
    // Usa los ejercicios: 4
    public List<String> errores(Pedido pedido) {
        // TODO ejercicio 5
        throw new UnsupportedOperationException("falta el ejercicio 5");
    }

    // Ejercicio 6: Separa los pedidos del día en válidos (true) y rechazados (false).
    // Usa los ejercicios: 5
    public Map<Boolean, List<Pedido>> clasificar() {
        // TODO ejercicio 6
        throw new UnsupportedOperationException("falta el ejercicio 6");
    }
}
