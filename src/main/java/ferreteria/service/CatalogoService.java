package ferreteria.service;

import java.util.*;
import java.util.function.Function;

import ferreteria.data.Datos;
import ferreteria.model.*;

public class CatalogoService {

    // Ejercicio 1: El proveedor entrega el catálogo como texto "codigo;nombre;precio;stock". Conviértelo en objetos.
    // Usa los ejercicios: -
    public List<Producto> cargar() {
        Function<String[], Producto> create = c -> new Producto(
                c[0], c[1], Double.parseDouble(c[2]), Integer.parseInt(c[3]));
        return Datos.CATALOGO.stream()
                .map(l -> l.split(";"))
                .map(create)
                .toList();
    }

    // Ejercicio 2: Para buscar rápido, indexa el catálogo por código (TreeMap).
    // Usa los ejercicios: 1
    public Map<String, Producto> indice() {
        // TODO ejercicio 2
        throw new UnsupportedOperationException("falta el ejercicio 2");
    }

    // Ejercicio 3: Busca un producto sin devolver null.
    // Usa los ejercicios: 2
    public Optional<Producto> buscar(String codigo) {
        // TODO ejercicio 3
        throw new UnsupportedOperationException("falta el ejercicio 3");
    }
}
