
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Optimizador {

    public List<String> optimizar(List<String> codigoOriginal) {

        List<String> optimizado = new ArrayList<>();
        Map<String, String> constantes = new HashMap<>();

        for (String linea : codigoOriginal) {

            String instruccion = linea.trim();

            if (instruccion.isEmpty()) {
                continue;
            }

            if (instruccion.endsWith(":")) {
                optimizado.add(instruccion);
                constantes.clear();
                continue;
            }

            if (instruccion.startsWith("ifFalse ")) {

                String condicion = instruccion.substring(8);
                condicion = sustituirConstantes(condicion, constantes);

                optimizado.add("ifFalse " + condicion);

                constantes.clear();
                continue;
            }

            if (instruccion.startsWith("goto ")) {
                optimizado.add(instruccion);
                constantes.clear();
                continue;
            }

            if (!instruccion.contains("=")) {
                optimizado.add(instruccion);
                continue;
            }

            String[] partes = instruccion.split("=", 2);

            String destino = partes[0].trim();
            String expresion = partes[1].trim();

            expresion = sustituirConstantes(
                expresion, constantes
            );

            expresion = simplificar(expresion);

            if (esNumero(expresion)) {
                constantes.put(destino, expresion);
            } else {
                constantes.remove(destino);
            }

            optimizado.add(destino + " = " + expresion);
        }

        return aplicarMirilla(optimizado);
    }

    // OPTIMIZACION DE MIRILLA
    private List<String> aplicarMirilla(List<String> codigo) {

        List<String> resultado = new ArrayList<>();

        for (int i = 0; i < codigo.size(); i++) {

            String actual = codigo.get(i).trim();

            if (actual.matches(
                "[a-zA-Z_][a-zA-Z0-9_]*\\s*=\\s*[a-zA-Z_][a-zA-Z0-9_]*")) {

                String[] partes = actual.split("=", 2);

                String destino = partes[0].trim();
                String origen = partes[1].trim();

                if (destino.equals(origen)) {
                    continue;
                }

                if (i + 1 < codigo.size()) {

                    String siguiente = codigo.get(i + 1).trim();

                    if (siguiente.equals(origen + " = " + destino)) {
                        i++;
                        continue;
                    }
                }
            }

            resultado.add(actual);
        }

        return resultado;
    }

    // PROPAGACION DE CONSTANTES
    private String sustituirConstantes(
            String expresion,
            Map<String, String> constantes) {

        Pattern patron = Pattern.compile(
            "[a-zA-Z_][a-zA-Z0-9_]*"
        );

        Matcher matcher = patron.matcher(expresion);
        StringBuffer resultado = new StringBuffer();

        while (matcher.find()) {

            String identificador = matcher.group();
            String valor = constantes.get(identificador);

            if (valor != null) {
                matcher.appendReplacement(
                    resultado,
                    Matcher.quoteReplacement(valor)
                );
            }
        }

        matcher.appendTail(resultado);

        return resultado.toString();
    }

    // PLEGADO DE CONSTANTES Y SIMPLIFICACION ALGEBRAICA
    private String simplificar(String expresion) {

        String[] partes = expresion.split("\\s+");

        if (partes.length != 3) {
            return expresion;
        }

        String a = partes[0];
        String operador = partes[1];
        String b = partes[2];

        if (esNumero(a) && esNumero(b)) {

            double x = Double.parseDouble(a);
            double y = Double.parseDouble(b);
            double resultado;

            switch (operador) {

                case "+":
                    resultado = x + y;
                    break;

                case "-":
                    resultado = x - y;
                    break;

                case "*":
                    resultado = x * y;
                    break;

                case "/":
                    if (y == 0) return expresion;
                    resultado = x / y;
                    break;

                default:
                    return expresion;
            }

            if (resultado == (long) resultado) {
                return String.valueOf((long) resultado);
            }

            return String.valueOf(resultado);
        }

        switch (operador) {

            case "+":
                if (esCero(a)) return b;
                if (esCero(b)) return a;
                break;

            case "-":
                if (esCero(b)) return a;
                break;

            case "*":
                if (esUno(a)) return b;
                if (esUno(b)) return a;
                if (esCero(a) || esCero(b)) return "0";
                break;

            case "/":
                if (esUno(b)) return a;
                break;
        }

        return expresion;
    }

    private boolean esNumero(String valor) {

        try {
            Double.parseDouble(valor);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean esCero(String valor) {
        return esNumero(valor)
            && Double.parseDouble(valor) == 0;
    }

    private boolean esUno(String valor) {
        return esNumero(valor)
            && Double.parseDouble(valor) == 1;
    }
}

