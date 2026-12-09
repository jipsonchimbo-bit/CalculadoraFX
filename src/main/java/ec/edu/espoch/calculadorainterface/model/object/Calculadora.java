package ec.edu.espoch.calculadorainterface.model.object;

public class Calculadora {

    private float numUno;
    private float numDos;

    public Calculadora() {
    }

    public Calculadora(float numUno, float numDos) {
        this.numUno = numUno;
        this.numDos = numDos;
    }

    public float getNumUno() {
        return numUno;
    }

    public void setNumUno(float numUno) {
        this.numUno = numUno;
    }

    public float getNumDos() {
        return numDos;
    }

    public void setNumDos(float numDos) {
        this.numDos = numDos;
    }
}