package ec.edu.espoch.calculadorainterface.model.stack;

import ec.edu.espoch.calculadorainterface.model.object.Calculadora;
import java.util.ArrayList;
import java.util.List;

public class PilaCalculadora {

    private final Calculadora[] vector;
    private int tope;

    public PilaCalculadora() {
        this(20);
    }

    public PilaCalculadora(int capacidad) {
        this.vector = new Calculadora[capacidad];
        this.tope = -1;
    }

    public boolean apilar(Calculadora calculadora) {
        if (estaLlena()) {
            return false;
        }
        vector[++tope] = calculadora;
        return true;
    }

    public Calculadora desapilar() {
        if (estaVacia()) {
            return null;
        }
        Calculadora ultimo = vector[tope];
        vector[tope] = null;
        tope--;
        return ultimo;
    }

    public Calculadora verTope() {
        return estaVacia() ? null : vector[tope];
    }

    public boolean estaVacia() {
        return tope == -1;
    }

    public boolean estaLlena() {
        return tope == vector.length - 1;
    }

    public int tamano() {
        return tope + 1;
    }

    public void limpiar() {
        for (int i = 0; i <= tope; i++) {
            vector[i] = null;
        }
        tope = -1;
    }

    public List<Calculadora> obtenerTodo() {
        List<Calculadora> elementos = new ArrayList<>(tope + 1);
        for (int i = tope; i >= 0; i--) {
            elementos.add(vector[i]);
        }
        return elementos;
    }
}