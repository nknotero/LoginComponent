package loginapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * Controlador de LoginView.fxml.
 * 
 * Cambio respecto a la aplicación original: cuando el login es correcto ya no
 * abre la ventana de facturas (Main.showReportView()). En su lugar
 * activa Login.isValidated y es la aplicación anfitriona la que decide
 * qué hacer a continuación.
 *
 * @author Nekane Otero Hernández
 * @version 1.0
 */
public class LoginController {

    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtPassword;

    @FXML
    private void handleLogin(ActionEvent event) {
        String usuario = txtUsuario.getText().trim();
        String password = txtPassword.getText();

        if (usuario.isEmpty() || password.isEmpty()) {
            mostrarModal("Error", "Por favor, complete todos los campos.");
            return;
        }

        if (MySQL.validarUsuario(usuario, password)) {
            // Antes: Main.showReportView();
            Login.isValidated.set(true);
        } else {
            mostrarModal("Acceso Denegado", "El nombre de usuario y/o contraseña es incorrecto.");
        }
    }

    @FXML
    private void handleIrConfiguracion(ActionEvent event) {
        Login.showConfigurationView();
    }

    /**
     * Muestra un aviso modal sobre la ventana del componente.
     *
     * @param titulo  título de la ventana de aviso
     * @param mensaje texto del aviso
     */
    public static void mostrarAviso(String titulo, String mensaje) {
        new LoginController().mostrarModal(titulo, mensaje);
    }

    private void mostrarModal(String titulo, String mensaje) {
        Stage ventanaPadre = Login.getPrimaryStage();

        // Ventana de fondo semitransparente y sin interacción mientras el modal está abierto.
        ventanaPadre.getScene().getRoot().setOpacity(0.5);
        ventanaPadre.getScene().getRoot().setMouseTransparent(true);

        Stage modal = new Stage();
        modal.initModality(Modality.APPLICATION_MODAL);
        modal.initOwner(ventanaPadre);
        modal.setTitle(titulo);

        VBox vbox = new VBox(15);
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(20));
        vbox.setStyle("-fx-background-color: #ffffff;");

        Label lblMensaje = new Label(mensaje);
        lblMensaje.setStyle("-fx-font-size: 14px; -fx-text-fill: #333333;");

        Button btnAceptar = new Button("Aceptar");
        btnAceptar.setStyle("-fx-background-color: #2b5876; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 15; -fx-cursor: hand;");
        btnAceptar.setOnAction(e -> modal.close());

        // Restaurar la ventana padre al cerrarse el modal, también si se cierra con la X.
        modal.setOnHidden(e -> {
            ventanaPadre.getScene().getRoot().setOpacity(1.0);
            ventanaPadre.getScene().getRoot().setMouseTransparent(false);
        });

        vbox.getChildren().addAll(lblMensaje, btnAceptar);
        modal.setScene(new Scene(vbox, 300, 150));
        modal.setResizable(false);
        modal.showAndWait();
    }
}
