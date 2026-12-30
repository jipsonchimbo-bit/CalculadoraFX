package ec.edu.espoch.calculadorainterface.model.queue;

import ec.edu.espoch.calculadorainterface.model.object.Calculadora;
import java.util.ArrayList;
import java.util.List;

public class ColaCalculadora {

    private final Calculadora[] vector;
    private int frente;
    private int fin;
    private int tamano;

    public ColaCalculadora() {
        this(20);
    }

    public ColaCalculadora(int capacidad) {
        this.vector = new Calculadora[capacidad];
        this.frente = 0;
        this.fin = 0;
        this.tamano = 0;
    }

    public boolean encolar(Calculadora calculadora) {
        if (estaLlena()) {
            return false;
        }
        vector[fin] = calculadora;
        fin = (fin + 1) % vector.length;
        tamano++;
        return true;
    }

    public Calculadora desencolar() {
        if (estaVacia()) {
            return null;
        }
        Calculadora atendido = vector[frente];
        vector[frente] = null;
        frente = (frente + 1) % vector.length;
        tamano--;
        return atendido;
    }

    public Calculadora frente() {
        return estaVacia() ? null : vector[frente];
    }

    public boolean estaVacia() {
        return tamano == 0;
    }

    public boolean estaLlena() {
        return tamano == vector.length;
    }

    public int tamano() {
        return tamano;
    }

    public void limpiar() {
        for (int i = 0; i < tamano; i++) {
            int indice = (frente + i) % vector.length;
            vector[indice] = null;
        }
        frente = 0;
        fin = 0;
        tamano = 0;
    }

    public List<Calculadora> obtenerTodo() {
        List<Calculadora> elementos = new ArrayList<>(tamano);
        for (int i = 0; i < tamano; i++) {
            int indice = (frente + i) % vector.length;
            elementos.add(vector[indice]);
        }
        return elementos;
    }
}