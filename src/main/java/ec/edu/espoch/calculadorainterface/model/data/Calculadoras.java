package ec.edu.espoch.calculadorainterface.model.data;

import ec.edu.espoch.calculadorainterface.model.access.InterCalculadora;
import ec.edu.espoch.calculadorainterface.model.object.Calculadora;

public class Calculadoras implements InterCalculadora {

    public Calculadoras() {
    }

    @Override
    public float sumar(Calculadora calculadora) {
        return calculadora.getNumUno() + calculadora.getNumDos();
    }
}