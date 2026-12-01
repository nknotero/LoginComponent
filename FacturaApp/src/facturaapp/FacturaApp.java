package facturaapp;

import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Aplicación de facturas del taller, preparada para ser lanzada desde otra
 * aplicación JavaFX (por ejemplo, tras un login correcto).
 *
 * @author Nekane Otero Hernández
 * @version 1.0
 */
public class FacturaApp {

    /** Ventana de la factura. */
    public static Stage factura_stage;

    /** Crea una instancia de la aplicación (no abre ninguna ventana todavía). */
    public FacturaApp() {
    }

    /**
     * Carga FacturaView.fxml y muestra la ventana de la factura.
     *
     * @throws IOException si no se puede cargar el .fxml
     */
    public void factura_app() throws IOException {
        if (factura_stage == null) {
            factura_stage = new Stage();
        }
        Parent root = FXMLLoader.load(getClass().getResource("FacturaView.fxml"));
        factura_stage.setTitle("Factura Taller de Mantenimiento");
        factura_stage.setScene(new Scene(root));
        factura_stage.setResizable(false);
        factura_stage.show();
    }
}
