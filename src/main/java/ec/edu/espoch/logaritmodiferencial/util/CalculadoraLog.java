
package ec.edu.espoch.logaritmodiferencial.util;

public class CalculadoraLog {

    public static boolean validar(String funcion) {
        return funcion != null && !funcion.trim().isEmpty();
    }

    public static String resolver(String funcion) {

        funcion = funcion.replace(" ", "");

        if (funcion.startsWith("ln(") && funcion.endsWith(")")) {

            String u = funcion.substring(3, funcion.length() - 1);
            String derivadaU = derivarPolinomio(u);
             if (derivadaU.equals("0")) {

        return "FUNCIÓN:\n"
                + "f(x) = ln(" + u + ")\n\n"
                + "FÓRMULA:\n"
                + "f'(x) = u' / u\n\n"
                + "IDENTIFICAMOS:\n"
                + "u = " + u + "\n"
                + "u' = 0\n\n"
                + "OBSERVACIÓN:\n"
                + "El valor ingresado es una constante.\n"
                + "Por lo tanto, su derivada es 0.\n\n"
                + "RESULTADO:\n"
                + "f'(x) = 0";
    }

            return "FUNCIÓN:\n"
                    + "f(x) = ln(" + u + ")\n\n"
                    + "FÓRMULA:\n"
                    + "f'(x) = u' / u\n\n"
                    + "IDENTIFICAMOS:\n"
                    + "u = " + u + "\n"
                    + "u' = " + derivadaU + "\n\n"
                    + "RESULTADO:\n"
                    + "f'(x) = (" + derivadaU + ") / (" + u + ")";
        }

        if (funcion.startsWith("log_") && funcion.contains("(") && funcion.endsWith(")")) {

            int inicioParentesis = funcion.indexOf("(");

            String base = funcion.substring(4, inicioParentesis);
            String u = funcion.substring(inicioParentesis + 1, funcion.length() - 1);
            String derivadaU = derivarPolinomio(u);
            if (derivadaU.equals("0")) {

    return "FUNCIÓN:\n"
            + "f(x) = log_" + base + "(" + u + ")\n\n"
            + "FÓRMULA:\n"
            + "f'(x) = u' / (u · ln(a))\n\n"
            + "IDENTIFICAMOS:\n"
            + "a = " + base + "\n"
            + "u = " + u + "\n"
            + "u' = 0\n\n"
            + "OBSERVACIÓN:\n"
            + "El valor ingresado es una constante.\n"
            + "Por lo tanto, su derivada es 0.\n\n"
            + "RESULTADO:\n"
            + "f'(x) = 0";
}

            return "FUNCIÓN:\n"
                    + "f(x) = log_" + base + "(" + u + ")\n\n"
                    + "FÓRMULA:\n"
                    + "f'(x) = u' / (u · ln(a))\n\n"
                    + "IDENTIFICAMOS:\n"
                    + "a = " + base + "\n"
                    + "u = " + u + "\n"
                    + "u' = " + derivadaU + "\n\n"
                    + "RESULTADO:\n"
                    + "f'(x) = (" + derivadaU + ") / ((" + u + ") · ln(" + base + "))";
        }

        return "Función no soportada.\n\n"
                + "Ejemplos válidos:\n"
                + "ln(x)\n"
                + "ln(x^2+1)\n"
                + "ln(x^3+5x)\n"
                + "log_2(x)\n"
                + "log_10(x^2+1)";
    }

private static String derivarPolinomio(String u) {

    u = u.replace(" ", "");

    // Si u es un número, es constante
    if (u.matches("\\d+")) {
        return "0";
    }

    if (u.equals("x")) {
        return "1";
    }

    if (u.matches("x\\^\\d+\\+\\d+")) {

        String termino = u.split("\\+")[0];

        int exponente = Integer.parseInt(
                termino.replace("x^", "")
        );

        int nuevoExponente = exponente - 1;

        if (nuevoExponente == 1) {
            return exponente + "x";
        }

        if (nuevoExponente == 0) {
            return String.valueOf(exponente);
        }

        return exponente + "x^" + nuevoExponente;
    }

    if (u.matches("\\d+x\\^\\d+\\+\\d+")) {

        String termino = u.split("\\+")[0];

        String[] partes = termino.split("x\\^");

        int coeficiente = Integer.parseInt(partes[0]);
        int exponente = Integer.parseInt(partes[1]);

        int nuevoCoeficiente = coeficiente * exponente;
        int nuevoExponente = exponente - 1;

        if (nuevoExponente == 1) {
            return nuevoCoeficiente + "x";
        }

        if (nuevoExponente == 0) {
            return String.valueOf(nuevoCoeficiente);
        }

        return nuevoCoeficiente + "x^" + nuevoExponente;
    }

    return "u'";
}
}

