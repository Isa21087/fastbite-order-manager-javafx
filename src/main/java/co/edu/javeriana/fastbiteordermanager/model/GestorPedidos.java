package co.edu.javeriana.fastbiteordermanager.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.LinkedHashMap;

/**
 * Gestiona la colección de pedidos y el catálogo de productos.
 * GRASP Creator crea instancias de Pedido.
 * GRASP Information Expert conoce el total de todos los pedidos.
 * SOLID SRP responsabilidad: gestionar la lista de pedidos.
 */
public class GestorPedidos {
    private List<Pedido> pedidos;
    private Map<String, Double> catalogo;

    public GestorPedidos() {
        this.pedidos = new ArrayList<>();
        this.catalogo = new LinkedHashMap<>();
        inicializarCatalogo();
    }

    private void inicializarCatalogo() {
        catalogo.put("Hamburguesa Clásica", 9000.0);
        catalogo.put("Hamburguesa Doble", 13500.0);
        catalogo.put("Papas Fritas", 5500.0);
        catalogo.put("Combo Familiar", 35000.0);
        catalogo.put("Bebida Grande", 4000.0);
        catalogo.put("Helado", 3500.0);
    }

    // GRASP Creator: GestorPedidos crea Pedidos porque los contiene
    public void agregarPedido(String cliente, String producto, int cantidad) {
        double precio = catalogo.getOrDefault(producto, 0.0);
        Pedido nuevoPedido = new Pedido(cliente, producto, cantidad, precio);
        pedidos.add(nuevoPedido);
    }

    public void eliminarPedido(Pedido pedido) {
        pedidos.remove(pedido);
    }

    public List<Pedido> getPedidos() {
        return new ArrayList<>(pedidos); // copia defensiva
    }

    public List<String> getNombresProductos() {
        return new ArrayList<>(catalogo.keySet());
    }

    // GRASP Information Expert: sabe calcular el total global
    public double calcularTotal() {
        double total = 0;
        for (Pedido p : pedidos) {
            total += p.getSubtotal();
        }
        return total;
    }
}