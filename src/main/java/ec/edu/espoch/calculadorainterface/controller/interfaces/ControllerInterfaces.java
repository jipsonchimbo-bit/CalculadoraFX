package ec.edu.espoch.calculadorainterface.controller.interfaces;

import ec.edu.espoch.calculadorainterface.controller.model.ControllerModel;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * FXML Controller class
 */
public class ControllerInterfaces implements Initializable {

    @FXML
    private TextField txtNumero1;
    @FXML
    private TextField txtNumero2;
    @FXML
    private Button btnCalcular;
    @FXML
    private Button btnLimpiar;
    @FXML
    private Label lblResultado;
    @FXML
    private Label lblError;

    private ControllerModel controllerModel;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        this.controllerModel = new ControllerModel(this);
        ocultarError();

        txtNumero1.setOnAction(this::handleCalcular);
        txtNumero2.setOnAction(this::handleCalcular);
    }

    @FXML
    private void handleCalcular(ActionEvent event) {
        controllerModel.controlarOperacion();
    }

    @FXML
    private void handleLimpiar(ActionEvent event) {
        txtNumero1.clear();
        txtNumero2.clear();
        lblResultado.setText("Resultado: --");
        ocultarError();
        txtNumero1.requestFocus();
    }

    public String getNumOne() {
        return txtNumero1.getText();
    }

    public String getNumTwo() {
        return txtNumero2.getText();
    }

    public void mostrar(float respuesta) {
        ocultarError();
        lblResultado.setText("Resultado: " + respuesta);
    }

    public void mostrarError() {
        lblResultado.setText("Resultado: --");
        lblError.setText("Ingresa números válidos (usa punto o coma como decimal).");
        lblError.setVisible(true);
        lblError.setManaged(true);
    }

    private void ocultarError() {
        lblError.setText("");
        lblError.setVisible(false);
        lblError.setManaged(false);
    }
}