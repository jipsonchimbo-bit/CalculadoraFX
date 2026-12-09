package ec.edu.espoch.calculadorainterface.controller.model;

import ec.edu.espoch.calculadorainterface.controller.interfaces.ControllerInterfaces;
import ec.edu.espoch.calculadorainterface.model.access.InterCalculadora;
import ec.edu.espoch.calculadorainterface.model.data.Calculadoras;
import ec.edu.espoch.calculadorainterface.model.object.Calculadora;

public class ControllerModel {

    private final ControllerInterfaces vista;
    private final InterCalculadora interCalculadora;

    public ControllerModel(ControllerInterfaces vista) {
        this.vista = vista;
        this.interCalculadora = new Calculadoras();
    }

    public void controlarOperacion() {
        try {
            String textoUno = vista.getNumOne().trim().replace(",", ".");
            String textoDos = vista.getNumTwo().trim().replace(",", ".");

            float numUno = Float.parseFloat(textoUno);
            float numDos = Float.parseFloat(textoDos);

            Calculadora calculadora = new Calculadora(numUno, numDos);
            float respuesta = interCalculadora.sumar(calculadora);

            vista.mostrar(respuesta);
        } catch (NumberFormatException e) {
            vista.mostrarError();
        }
    }
}