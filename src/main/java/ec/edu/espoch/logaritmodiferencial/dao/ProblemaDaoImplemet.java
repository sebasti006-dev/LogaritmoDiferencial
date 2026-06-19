package ec.edu.espoch.logaritmodiferencial.dao;

import ec.edu.espoch.logaritmodiferencial.model.Problema;

public class ProblemaDaoImplemet implements ProblemaDao {

    private Problema ultimoProblema;

    public void guardar(Problema problema) {
        this.ultimoProblema = problema;

    }

    public Problema getUltimoProblema() {
        return ultimoProblema;
    }

    public void setUltimoProblema(Problema ultimoProblema) {
        this.ultimoProblema = ultimoProblema;
    }

}
