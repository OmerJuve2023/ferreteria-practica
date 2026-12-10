package ferreteria.model;

public record Pedido(int id, Cliente cliente, java.util.List<ItemPedido> items) {}
