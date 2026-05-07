package co.edu.javeriana.fastbiteordermanager.view;

import co.edu.javeriana.fastbiteordermanager.controller.PedidoController;
import co.edu.javeriana.fastbiteordermanager.model.Pedido;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

/**
 * Vista MVC: construye la UI y registra los handlers.
 * SOLID SRP: solo responsabilidad de presentación.
 * GRASP Low Coupling: no conoce GestorPedidos, solo habla con el controller.
 */
public class PedidoView {

    private PedidoController controller;
    private VBox root;

    // Controles (campos que necesitamos leer/actualizar)
    private TextField txtCliente;
    private ComboBox<String> cmbProducto;
    private TextField txtCantidad;
    private ListView<Pedido> listPedidos;
    private Label lblTotal;
    private Label lblMensaje;

    public PedidoView(PedidoController controller) {
        this.controller = controller;
        construirUI();
    }

    private void construirUI() {
        root = new VBox(10);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: #f5f5f5;");

        // --- Título ---
        Label titulo = new Label("FastBite Order Manager");
        titulo.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        titulo.setTextFill(Color.web("#1F4E79"));

        // --- Formulario de entrada ---
        GridPane form = new GridPane();
        form.setHgap(10);
        form.setVgap(8);
        form.setPadding(new Insets(12));
        form.setStyle("-fx-background-color: white; -fx-border-color: #cccccc;");

        txtCliente = new TextField();
        txtCliente.setPromptText("Nombre del cliente");

        cmbProducto = new ComboBox<>();
        cmbProducto.getItems().addAll(controller.getProductosDisponibles());
        cmbProducto.setPromptText("Seleccione un producto");
        cmbProducto.setPrefWidth(220);

        txtCantidad = new TextField("1");
        txtCantidad.setPrefWidth(60);

        form.add(new Label("Cliente:"), 0, 0);
        form.add(txtCliente, 1, 0);
        form.add(new Label("Producto:"), 0, 1);
        form.add(cmbProducto, 1, 1);
        form.add(new Label("Cantidad:"), 0, 2);
        form.add(txtCantidad, 1, 2);

        Button btnAgregar = new Button("Agregar Pedido");
        btnAgregar.setStyle("-fx-background-color:#2E75B6; -fx-text-fill:white; -fx-font-weight:bold;");
        btnAgregar.setOnAction(e -> manejarAgregarPedido());

        // --- Mensaje de validación ---
        lblMensaje = new Label("");
        lblMensaje.setTextFill(Color.RED);

        // --- Lista de pedidos ---
        listPedidos = new ListView<>();
        listPedidos.setPrefHeight(180);

        Button btnEliminar = new Button("Eliminar Seleccionado");
        btnEliminar.setStyle("-fx-background-color:#C0392B; -fx-text-fill:white;");
        btnEliminar.setOnAction(e -> manejarEliminarPedido());

        // --- Total ---
        lblTotal = new Label("Total acumulado: $0");
        lblTotal.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        lblTotal.setTextFill(Color.web("#1E6B2E"));

        root.getChildren().addAll(
                titulo, form, btnAgregar, lblMensaje,
                new Separator(), listPedidos, btnEliminar, lblTotal
        );
    }

    // --- Handlers de eventos ---

    private void manejarAgregarPedido() {
        boolean exito = controller.agregarPedido(
                txtCliente.getText(),
                cmbProducto.getValue(),
                txtCantidad.getText()
        );
        if (exito) {
            lblMensaje.setText("");
            txtCliente.clear();
            cmbProducto.setValue(null);
            txtCantidad.setText("1");
            actualizarVista();
        } else {
            lblMensaje.setText("Error: verifique que todos los campos sean válidos.");
        }
    }

    private void manejarEliminarPedido() {
        Pedido seleccionado = listPedidos.getSelectionModel().getSelectedItem();
        controller.eliminarPedido(seleccionado);
        actualizarVista();
    }

    private void actualizarVista() {
        ObservableList<Pedido> items = FXCollections.observableArrayList(
                controller.getPedidos()
        );
        listPedidos.setItems(items);
        lblTotal.setText(String.format("Total acumulado: $%.0f", controller.getTotal()));
    }

    public VBox getRoot() { return root; }
}