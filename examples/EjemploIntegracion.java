import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import loginapp.Login;

/**
 * Ejemplo mínimo de integración de loginapp.jar.
 * Muestra el login y, cuando el usuario se valida, abre la ventana principal.
 */
public class EjemploIntegracion extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        // 1. Escuchar el estado de validación ANTES de mostrar el login.
        Login.isValidated.addListener((obs, antes, ahora) -> {
            if (ahora) {
                Login.login_stage.close();           // cerrar el login
                Stage principal = new Stage();       // abrir la aplicación propia
                principal.setTitle("Aplicación principal");
                principal.setScene(new Scene(new StackPane(new Label("Acceso concedido")), 300, 150));
                principal.show();
            }
        });

        // 2. Mostrar el login.
        new Login().login();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
