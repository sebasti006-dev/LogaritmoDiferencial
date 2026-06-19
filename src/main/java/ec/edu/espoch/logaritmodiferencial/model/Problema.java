package ec.edu.espoch.logaritmodiferencial.model;

public class Problema {

    private String funcion;
    private String resultado;

    public Problema() {
    }

    public Problema(String funcion, String resultado) {
        this.funcion = funcion;
        this.resultado = resultado;
    }

    public String getFuncion() {
        return funcion;
    }

    public void setFuncion(String funcion) {
        this.funcion = funcion;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }

}
