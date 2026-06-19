package ec.edu.espoch.logaritmodiferencial.model;

import ec.edu.espoch.logaritmodiferencial.util.CalculadoraLog;

public class DiferenciacionLog extends OperacionMath {


    @Override
    public Problema resolver(Problema problema) {

        String resultado =
                CalculadoraLog.resolver(problema.getFuncion());

        problema.setResultado(resultado);

        return problema;
    }
}
    

