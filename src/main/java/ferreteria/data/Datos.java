package ferreteria.data;

import java.util.List;
import ferreteria.model.*;

public final class Datos {
    private Datos() {}

    public static final List<String> CATALOGO = List.of(
            "F12;Fierro corrugado 1/2;42.50;200",
            "ALU;Calamina aluzinc;38.00;120",
            "TUB;Tubo cuadrado;55.00;30",
            "CLA;Clavos x kg;7.50;80",
            "CEM;Cemento;29.00;50");

    private static final Cliente ANDES = new Cliente("Constructora Andes", "constructora");
    private static final Cliente ROSA = new Cliente("Rosa Díaz", "frecuente");
    private static final Cliente LUIS = new Cliente("Luis Paz", "nuevo");

    public static final List<Pedido> PEDIDOS = List.of(
            new Pedido(1, ANDES, List.of(new ItemPedido("F12", 100), new ItemPedido("CEM", 35))),
            new Pedido(2, ROSA, List.of(new ItemPedido("ALU", 20), new ItemPedido("CLA", 5))),
            new Pedido(3, LUIS, List.of(new ItemPedido("TUB", 15))),
            new Pedido(4, LUIS, List.of(new ItemPedido("TUB", 90))),
            new Pedido(5, ROSA, List.of(new ItemPedido("PIN", 2), new ItemPedido("CLA", 0))),
            new Pedido(6, ANDES, List.of(new ItemPedido("ALU", 90))));
}
