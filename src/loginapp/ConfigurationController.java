package loginapp;

import java.io.IOException;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;


/**
 * Controlador de ConfigurationView.fxml: permite cambiar los
 * parámetros de acceso a la base de datos y los guarda mediante
 * DatabaseConfig.
 *
 * @author Nekane Otero Hernández
 * @version 1.0
 */
public class ConfigurationController {

    @FXML private TextField txtHost, txtPuerto, txtBaseDatos, txtUsuarioBD, txtTabla, txtColumnaUsuario, txtColumnaPassword;
    @FXML private PasswordField txtPasswordBD;

    @FXML
    private void initialize() {
        txtHost.setText(DatabaseConfig.get("host"));
        txtPuerto.setText(DatabaseConfig.get("port"));
        txtBaseDatos.setText(DatabaseConfig.get("database"));
        txtUsuarioBD.setText(DatabaseConfig.get("user"));
        txtPasswordBD.setText(DatabaseConfig.get("password"));
        txtTabla.setText(DatabaseConfig.get("table"));
        txtColumnaUsuario.setText(DatabaseConfig.get("usernameColumn"));
        txtColumnaPassword.setText(DatabaseConfig.get("passwordColumn"));
    }

    @FXML
    private void handleGuardar(ActionEvent event) {
        String host = txtHost.getText().trim();
        String puerto = txtPuerto.getText().trim();
        String bd = txtBaseDatos.getText().trim();
        String usuario = txtUsuarioBD.getText().trim();
        String tabla = txtTabla.getText().trim();
        String columnaUsuario = txtColumnaUsuario.getText().trim();
        String columnaPassword = txtColumnaPassword.getText().trim();

        if (host.isEmpty() || puerto.isEmpty() || bd.isEmpty() || usuario.isEmpty() || tabla.isEmpty()
                || columnaUsuario.isEmpty() || columnaPassword.isEmpty()) {
            LoginController.mostrarAviso("Campos obligatorios", "Completa todos los campos excepto la contraseña.");
            return;
        }
        if (!puerto.matches("\\d{1,5}") || Integer.parseInt(puerto) > 65535 || Integer.parseInt(puerto) < 1) {
            LoginController.mostrarAviso("Puerto no válido", "Introduce un puerto entre 1 y 65535.");
            return;
        }
        if (!bd.matches("[A-Za-z0-9_]+") || !tabla.matches("[A-Za-z0-9_]+")
                || !columnaUsuario.matches("[A-Za-z0-9_]+") || !columnaPassword.matches("[A-Za-z0-9_]+")) {
            LoginController.mostrarAviso("Nombre no válido",
                    "La base de datos, la tabla y las columnas solo pueden contener letras, números y guion bajo.");
            return;
        }

        try {
            DatabaseConfig.save(host, puerto, bd, usuario, txtPasswordBD.getText(), tabla, columnaUsuario, columnaPassword);
            LoginController.mostrarAviso("Configuración guardada", "La configuración se guardó en tu ordenador.");
            Login.showLoginView();
        } catch (IOException e) {
            LoginController.mostrarAviso("Error", "No se pudo guardar la configuración: " + e.getMessage());
        }
    }

    @FXML
    private void handleVolver(ActionEvent event) {
        Login.showLoginView();
    }
}
