module co.edu.javeriana.fastbiteordermanager {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens co.edu.javeriana.fastbiteordermanager to javafx.fxml;
    exports co.edu.javeriana.fastbiteordermanager;
}