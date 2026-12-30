package ec.edu.espoch.calculadorainterface.controller.model;

import ec.edu.espoch.calculadorainterface.controller.interfaces.ControllerInterfaces;
import ec.edu.espoch.calculadorainterface.model.access.InterCalculadora;
import ec.edu.espoch.calculadorainterface.model.data.Calculadoras;
import ec.edu.espoch.calculadorainterface.model.object.Calculadora;
import ec.edu.espoch.calculadorainterface.model.queue.ColaCalculadora;

public class ControllerModel {

    private final ControllerInterfaces vista;
    private final InterCalculadora interCalculadora;
    private final ColaCalculadora colaCalculadora;

    public ControllerModel(ControllerInterfaces vista) {
        this.vista = vista;
        this.interCalculadora = new Calculadoras();
        this.colaCalculadora = new ColaCalculadora();
    }

    public void controlarOperacion() {
        try {
            String textoUno = vista.getNumOne().trim().replace(",", ".");
            String textoDos = vista.getNumTwo().trim().replace(",", ".");

            float numUno = Float.parseFloat(textoUno);
            float numDos = Float.parseFloat(textoDos);

            Calculadora calculadora = new Calculadora(numUno, numDos);
            float respuesta = interCalculadora.sumar(calculadora);

            colaCalculadora.encolar(calculadora);
            vista.mostrar(respuesta);
            vista.actualizarCola(colaCalculadora);
        } catch (NumberFormatException e) {
            vista.mostrarError();
        }
    }

    public void atenderSiguienteCola() {
        Calculadora siguiente = colaCalculadora.desencolar();
        if (siguiente == null) {
            vista.mostrarMensajeCola("Cola vacía");
        } else {
            float suma = interCalculadora.sumar(siguiente);
            vista.mostrarMensajeCola(
                "Atendido: " + siguiente.getNumUno() + " + " + siguiente.getNumDos() + " = " + suma
            );
        }
        vista.actualizarCola(colaCalculadora);
    }
}