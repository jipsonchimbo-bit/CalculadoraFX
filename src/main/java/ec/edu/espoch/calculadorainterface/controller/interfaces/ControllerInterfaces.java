package ec.edu.espoch.calculadorainterface.controller.interfaces;

import ec.edu.espoch.calculadorainterface.controller.model.ControllerModel;
import ec.edu.espoch.calculadorainterface.model.object.Calculadora;
import ec.edu.espoch.calculadorainterface.model.queue.ColaCalculadora;
import ec.edu.espoch.calculadorainterface.model.stack.PilaCalculadora;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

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
    private Button btnAtenderCola;
    @FXML
    private Button btnVerTope;
    @FXML
    private Button btnDesapilar;
    @FXML
    private Button btnEliminarHistorial;
    @FXML
    private Label lblResultado;
    @FXML
    private Label lblError;
    @FXML
    private TextArea txtCola;
    @FXML
    private TextArea txtPila;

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

    @FXML
    private void handleAtenderCola(ActionEvent event) {
        controllerModel.atenderSiguienteCola();
    }

    @FXML
    private void handleVerTope(ActionEvent event) {
        controllerModel.verTopePila();
    }

    @FXML
    private void handleDesapilar(ActionEvent event) {
        controllerModel.desapilarUltimo();
    }

    @FXML
    private void handleEliminarHistorial(ActionEvent event) {
        controllerModel.eliminarHistorial();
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

    public void mostrarMensajeCola(String mensaje) {
        ocultarError();
        lblResultado.setText(mensaje);
    }

    public void actualizarEstructuras(ColaCalculadora cola, PilaCalculadora pila) {
        if (txtCola != null) {
            txtCola.setText(formatearLista(cola.obtenerTodo()));
        }
        if (txtPila != null) {
            txtPila.setText(formatearLista(pila.obtenerTodo()));
        }
    }

    private String formatearLista(Iterable<Calculadora> elementos) {
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Calculadora c : elementos) {
            sb.append(i++)
              .append(". ")
              .append(c.getNumUno())
              .append(" + ")
              .append(c.getNumDos())
              .append(" = ")
              .append(c.getNumUno() + c.getNumDos())
              .append("\n");
        }
        return sb.toString();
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