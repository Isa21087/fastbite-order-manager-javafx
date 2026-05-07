package co.edu.javeriana.fastbiteordermanager.controller;
import co.edu.javeriana.fastbiteordermanager.model.GestorPedidos;
import co.edu.javeriana.fastbiteordermanager.model.Pedido;
import java.util.List;

/**
 * Controlador MVC: recibe eventos de la vista y coordina el modelo.
 * GRASP Controller: maneja los eventos del sistema.
 * SOLID SRP: su única responsabilidad es coordinar vista y modelo.
 */
public class PedidoController {

    private GestorPedidos gestor;

    // SOLID DIP: el controlador depende de la abstracción, no la crea
    public PedidoController(GestorPedidos gestor) {
        this.gestor = gestor;
    }

    /**
     * Maneja el evento 'Agregar Pedido'.
     * Valida los datos y delega la creación al modelo.
     */
    public boolean agregarPedido(String cliente, String producto, String cantidadStr) {
        // Validación básica (Boundary responsibility)
        if (cliente == null || cliente.trim().isEmpty()) return false;
        if (producto == null || producto.isEmpty()) return false;
        try {
            int cantidad = Integer.parseInt(cantidadStr.trim());
            if (cantidad <= 0) return false;
            gestor.agregarPedido(cliente.trim(), producto, cantidad);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Maneja el evento 'Eliminar Pedido'.
     */
    public void eliminarPedido(Pedido pedido) {
        if (pedido != null) {
            gestor.eliminarPedido(pedido);
        }
    }

    // Métodos de consulta para la vista
    public List<Pedido> getPedidos() { return gestor.getPedidos(); }

    public List<String> getProductosDisponibles() {
        return gestor.getNombresProductos();
    }

    public double getTotal() { return gestor.calcularTotal(); }
}