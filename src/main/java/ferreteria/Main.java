package ferreteria;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;
import ferreteria.data.Datos;
import ferreteria.model.*;
import ferreteria.service.*;

public class Main {
    public static void main(String[] args) {
        var catalogo = new CatalogoService();
        var validacion = new ValidacionService(catalogo);
        var precios = new PrecioService(catalogo);
        var ventas = new VentaService(catalogo, validacion, precios);
        var reportes = new ReporteService(catalogo, validacion, ventas);
        verificar(1, () -> catalogo.cargar().size(), "5");
        verificar(2, () -> catalogo.indice().keySet(), "[ALU, CEM, CLA, F12, TUB]");
        verificar(3, () -> catalogo.buscar("X99").isPresent(), "false");
        verificar(4, () -> validacion.reglas().keySet(), "[producto inexistente, cantidad inválida, sin stock]");
        verificar(5, () -> validacion.errores(Datos.PEDIDOS.get(3)), "[sin stock]");
        verificar(6, () -> validacion.clasificar().get(false).stream().map(Pedido::id).toList(), "[4, 5]");
        verificar(7, () -> precios.subtotal(Datos.PEDIDOS.get(0)), "5265.0");
        verificar(8, () -> precios.aplicarDescuento(Datos.PEDIDOS.get(0).cliente(), 1000), "900.0");
        verificar(9, () -> precios.emitir(Datos.PEDIDOS.get(0)), "Comprobante[pedidoId=1, cliente=Constructora Andes, total=5591.43]");
        verificar(10, () -> ventas.facturar().size(), "4");
        verificar(11, () -> ventas.unidadesVendidas(), "{ALU=110, CEM=35, CLA=5, F12=100, TUB=15}");
        verificar(12, () -> ventas.stockFinal(), "{ALU=10, CEM=15, CLA=75, F12=100, TUB=15}");
        verificar(13, () -> reportes.porReponer(20), "[Calamina aluzinc, Cemento, Tubo cuadrado]");
        verificar(14, () -> reportes.totalDelDia(), "11090.97");
        verificar(15, () -> reportes.comprasPorCliente().keySet(), "[Constructora Andes, Luis Paz, Rosa Díaz]");
        verificar(16, () -> reportes.mejorCliente(), "Optional[Constructora Andes]");
        verificar(17, () -> reportes.topProductos(2), "[Calamina aluzinc, Fierro corrugado 1/2]");
        verificar(18, () -> avisos(reportes), "[Pedido 4: sin stock, Pedido 5: producto inexistente, cantidad inválida]");
        verificar(19, () -> reportes.cierre(), "Total: S/ 11090.97 | Mejor cliente: Constructora Andes | Reponer: Calamina aluzinc, Cemento, Tubo cuadrado");
    }

    private static List<String> avisos(ReporteService reportes) {
        List<String> enviados = new ArrayList<>();
        reportes.notificarRechazos(enviados::add);
        return enviados;
    }

    private static void verificar(int n, Supplier<Object> ejercicio, String esperado) {
        try {
            String obtenido = String.valueOf(ejercicio.get());
            System.out.println(obtenido.equals(esperado)
                    ? "OK        " + n + " -> " + obtenido
                    : "FALLA     " + n + " | esperado: " + esperado + " | obtenido: " + obtenido);
        } catch (UnsupportedOperationException e) {
            System.out.println("PENDIENTE " + n + " (" + e.getMessage() + ")");
        } catch (RuntimeException e) {
            System.out.println("ERROR     " + n + " | " + e);
        }
    }
}
