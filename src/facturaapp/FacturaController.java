package facturaapp;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.print.PageLayout;
import javafx.print.PrinterJob;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.transform.Scale;

/**
 * Controlador de FacturaView.fxml.
 * Calcula el subtotal, el I.G.I.C. y el total según los servicios marcados.
 *
 * @author Nekane Otero Hernández
 * @version 1.0
 */
public class FacturaController {

    // Controles del cliente
    @FXML private TextField txtPresupuestoId;
    @FXML private TextField txtNombre;
    @FXML private TextField txtApellidos;
    @FXML private TextField txtTelefono;
    @FXML private TextField txtDni;

    // CheckBoxes de servicios
    @FXML private CheckBox chkAceite;
    @FXML private CheckBox chkNeumaticos;
    @FXML private CheckBox chkFrenosDelanteros;
    @FXML private CheckBox chkFrenosTraseros;
    @FXML private CheckBox chkLavado;
    @FXML private CheckBox chkFiltros;
    @FXML private CheckBox chkBateria;

    // Etiquetas de resultado
    @FXML private Label lblSubtotal;
    @FXML private Label lblIgic;
    @FXML private Label lblTotal;

    private final double[] precios = {
        79.54, // Cambio de aceite
        19.95, // Revisión neumáticos
        90.23, // Pastillas delanteras
        90.23, // Pastillas traseras
        49.45, // Lavado de motor
        19.95, // Revisión y cambio de filtros
        19.95  // Comprobación batería
    };

    private final double IGIC_PORCENTAJE = 0.07; // 7% de IGIC

    @FXML
    private void initialize() {
        actualizarTotales();
    }

    /** Recalcula subtotal, I.G.I.C. y total. Se ejecuta al marcar o desmarcar un servicio. */
    @FXML
    private void actualizarTotales() {
        double subtotal = calcularSubtotal();
        double igic = subtotal * IGIC_PORCENTAJE;
        double total = subtotal + igic;

        lblSubtotal.setText(String.format("%.2f €", subtotal));
        lblIgic.setText(String.format("%.2f €", igic));
        lblTotal.setText(String.format("%.2f €", total));
    }
    
    /** Mira si cada servicio está seleccionado y le suma el precio. */
    private double calcularSubtotal() {
        double subtotal = 0.0;
        if (chkAceite.isSelected()) subtotal += precios[0];
        if (chkNeumaticos.isSelected()) subtotal += precios[1];
        if (chkFrenosDelanteros.isSelected()) subtotal += precios[2];
        if (chkFrenosTraseros.isSelected()) subtotal += precios[3];
        if (chkLavado.isSelected()) subtotal += precios[4];
        if (chkFiltros.isSelected()) subtotal += precios[5];
        if (chkBateria.isSelected()) subtotal += precios[6];
        return subtotal;
    }

}
