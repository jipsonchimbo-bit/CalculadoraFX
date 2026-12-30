package ec.edu.espoch.calculadorainterface.controller.model;

import ec.edu.espoch.calculadorainterface.controller.interfaces.ControllerInterfaces;
import ec.edu.espoch.calculadorainterface.model.access.InterCalculadora;
import ec.edu.espoch.calculadorainterface.model.data.Calculadoras;
import ec.edu.espoch.calculadorainterface.model.object.Calculadora;
import ec.edu.espoch.calculadorainterface.model.queue.ColaCalculadora;
import ec.edu.espoch.calculadorainterface.model.stack.PilaCalculadora;

public class ControllerModel {

    private final ControllerInterfaces vista;
    private final InterCalculadora interCalculadora;
    private final ColaCalculadora colaCalculadora;
    private final PilaCalculadora pilaCalculadora;

    public ControllerModel(ControllerInterfaces vista) {
        this.vista = vista;
        this.interCalculadora = new Calculadoras();
        this.colaCalculadora = new ColaCalculadora();
        this.pilaCalculadora = new PilaCalculadora();
    }

    public void controlarOperacion() {
        try {
            String textoUno = vista.getNumOne().trim().replace(",", ".");
            String textoDos = vista.getNumTwo().trim().replace(",", ".");

            float numUno = Float.parseFloat(textoUno);
            float numDos = Float.parseFloat(textoDos);

            Calculadora calculadora = new Calculadora(numUno, numDos);
            float respuesta = interCalculadora.sumar(calculadora);

            boolean encolado = colaCalculadora.encolar(calculadora);
            boolean apilado = pilaCalculadora.apilar(calculadora);

            vista.mostrar(respuesta);
            if (!encolado || !apilado) {
                vista.mostrarMensajeCola("Aviso: la cola o la pila alcanzó su capacidad máxima.");
            }
            vista.actualizarEstructuras(colaCalculadora, pilaCalculadora);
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
                "Atendido (FIFO): " + siguiente.getNumUno() + " + " + siguiente.getNumDos() + " = " + suma
            );
        }
        vista.actualizarEstructuras(colaCalculadora, pilaCalculadora);
    }

    public void desapilarUltimo() {
        Calculadora ultimo = pilaCalculadora.desapilar();
        if (ultimo == null) {
            vista.mostrarMensajeCola("Pila vacía");
        } else {
            float suma = interCalculadora.sumar(ultimo);
            vista.mostrarMensajeCola(
                "Desapilado (LIFO): " + ultimo.getNumUno() + " + " + ultimo.getNumDos() + " = " + suma
            );
        }
        vista.actualizarEstructuras(colaCalculadora, pilaCalculadora);
    }

    public void verTopePila() {
        Calculadora tope = pilaCalculadora.verTope();
        if (tope == null) {
            vista.mostrarMensajeCola("Pila vacía");
        } else {
            float suma = interCalculadora.sumar(tope);
            vista.mostrarMensajeCola(
                "Tope (LIFO): " + tope.getNumUno() + " + " + tope.getNumDos() + " = " + suma
            );
        }
    }

    public void eliminarHistorial() {
        colaCalculadora.limpiar();
        pilaCalculadora.limpiar();
        vista.mostrarMensajeCola("Historial eliminado (cola y pila vacías).");
        vista.actualizarEstructuras(colaCalculadora, pilaCalculadora);
    }
}