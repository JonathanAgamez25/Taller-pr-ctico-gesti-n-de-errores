package utils;

import services.Pedido;
import java.util.ArrayList;
import java.util.List;

public class Sistema {
    private static Sistema instance;
    private List<Pedido> pedidos;

    private Sistema() {
        pedidos = new ArrayList<>();
    }

    public static Sistema getInstance() {
        if (instance == null) {
            instance = new Sistema();
        }
        return instance;
    }

    public void registrarPedido(Pedido pedido) {
        pedidos.add(pedido);
    }

    public void mostrarPedidos() {
        for (Pedido p : pedidos) {
            System.out.println("Pedido de " + p.getCliente().getNombre() + " | Total: $" + p.getTotal());
        }
    }
}
