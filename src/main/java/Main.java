import models.Cliente;
import models.Producto;
import services.Pedido;
import services.PedidoFactory;
import utils.Sistema;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Proyecto 3 Java ===");

        // Inicializamos el sistema (Singleton)
        Sistema sistema = Sistema.getInstance();

        // Crear cliente
        Cliente cliente = new Cliente("Juan Pérez", 101);

        // Crear productos
        Producto libro = new Producto("Libro", 50.0);
        Producto laptop = new Producto("Laptop", 2500.0);

        // Crear pedido con Factory
        Pedido pedido = PedidoFactory.crearPedido(cliente);
        pedido.agregarProducto(libro);
        pedido.agregarProducto(laptop);

        // Registrar en el sistema
        sistema.registrarPedido(pedido);

        // Mostrar pedidos
        sistema.mostrarPedidos();
    }
}
