package facturaapp;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import loginapp.*;      // importa todas las clases del paquete loginapp
import facturaapp.*;    // importa todas las clases del paquete facturaapp
import javafx.application.*;
import javafx.stage.Stage;
import java.lang.Exception;

/**
 * Lanzador: une el componente de login (loginapp.jar) con la aplicación de
 * facturas (facturaapp.jar). La clase hereda de Application.
 *
 * Flujo: se muestra el login. Cuando Login.isValidated pasa a true se abre
 * la ventana de facturas y se cierra la del login.
 * 
 * @author Nekane Otero Hernández
 * @version 1.0
 */


public class FacturaApp_Launcher extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Login logger = new Login();
        try {logger.login();} catch(Exception e) {e.printStackTrace(System.out);}
            Login.isValidated.addListener((obs,oldValue,newValue) -> {

            if (newValue) {
                Login.login_stage.close();
                FacturaApp my_app = new FacturaApp();
                try {my_app.factura_app();
                } catch(Exception e) {
                    e.printStackTrace(System.out);
                }
            }
        });
    }

    public static void main(String[] args) {

        launch();
    }

}
