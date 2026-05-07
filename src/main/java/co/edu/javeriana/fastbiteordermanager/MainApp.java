package co.edu.javeriana.fastbiteordermanager;

import co.edu.javeriana.fastbiteordermanager.controller.PedidoController;
import co.edu.javeriana.fastbiteordermanager.model.GestorPedidos;
import co.edu.javeriana.fastbiteordermanager.view.PedidoView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Punto de entrada de la aplicación JavaFX.
 * SOLID SRP: solo inicializa y conecta los componentes MVC.
 * GRASP Low Coupling: no contiene lógica de negocio ni de vista.
 */
public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) {
        // 1. Crear el modelo
        GestorPedidos gestor = new GestorPedidos();

        // 2. Crear el controlador (recibe el modelo)
        PedidoController controller = new PedidoController(gestor);

        // 3. Crear la vista (recibe el controlador)
        PedidoView view = new PedidoView(controller);

        // 4. Configurar el Stage
        Scene scene = new Scene(view.getRoot(), 520, 500);
        primaryStage.setTitle("FastBite Order Manager");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}