package loginapp;

import java.io.IOException;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Punto de entrada del componente de login.
 * 
 * Esta clase sustituye a la antigua clase Main de la aplicación.
 * Ya no hereda de javafx.application.Application y no
 * tiene método main: el ciclo de vida de JavaFX lo gestiona la
 * aplicación que integra el componente. Lo único que esta debe hacer es:
 * - crear un objeto Login y llamar a login();
 * - escuchar la propiedad isValidated para saber cuándo el
 *   usuario se ha autenticado correctamente.
 *
 * @author Nekane Otero Hernández
 * @version 1.0
 */
public class Login {

    /** Ventana del componente. Se reutiliza para el login y para la configuración de la base de datos. */
    public static Stage login_stage;

    /**
     * Indicador de estado del login. Pasa a true cuando el usuario y la
     * contraseña se validan con la base de datos. 
     */
    public static final BooleanProperty isValidated = new SimpleBooleanProperty(false);

    /** Crea una instancia del componente (no abre ninguna ventana todavía). */
    public Login() {
    }

    /**
     * Muestra la ventana de login.
     *
     * @throws IOException si no se puede cargar alguno de los ficheros .fxml
     */
    public void login() throws IOException {
        isValidated.set(false);
        if (login_stage == null) {
            login_stage = new Stage();
            login_stage.setResizable(false);
        }
        showLoginView();
        login_stage.show();
    }

    /** Muestra la vista de login en la ventana del componente. */
    public static void showLoginView() {
        try {
            cargarVista("LoginView.fxml", "Login / Acceso", 400, 450);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /** Muestra la vista de configuración de la base de datos en la ventana del componente. */
    public static void showConfigurationView() {
        try {
            cargarVista("ConfigurationView.fxml", "Configuración de base de datos", 440, 790);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Ventana propietaria de los diálogos modales del componente.
     *
     * @return la ventana login_stage
     */
    public static Stage getPrimaryStage() {
        return login_stage;
    }

    /**
     * Carga un .fxml y lo muestra en login_stage. 
     * Se usa Login.class.getResource con ruta relativa para que 
     * funcione igual desde el IDE que desde el .jar.
     */
    private static void cargarVista(String fxml, String titulo, double ancho, double alto) throws IOException {
        Parent root = new FXMLLoader(Login.class.getResource(fxml)).load();
        Scene scene = new Scene(root, ancho, alto);
        scene.getStylesheets().add(Login.class.getResource("style.css").toExternalForm());
        login_stage.setTitle(titulo);
        login_stage.setScene(scene);
        login_stage.sizeToScene();
        login_stage.centerOnScreen();
    }
}
