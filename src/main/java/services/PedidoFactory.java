package services;

import models.Cliente;

public class PedidoFactory {
    public static Pedido crearPedido(Cliente cliente) {
        return new Pedido(cliente);
    }
}
