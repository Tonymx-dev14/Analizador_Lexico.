
import java.util.ArrayList;
import java.util.List;

public class GeneradorTAC {

    private List<String> codigo;
    private int contadorTemporales;
    private int contadorEtiquetas;

    public GeneradorTAC() {
        codigo = new ArrayList<>();
        contadorTemporales = 0;
        contadorEtiquetas = 0;
    }

    public List<String> generar(NodoAST raiz) {
        codigo.clear();
        contadorTemporales = 0;
        contadorEtiquetas = 0;

        if (raiz != null) {
            recorrer(raiz);
        }

        return codigo;
    }

    private void recorrer(NodoAST nodo) {
        if (nodo == null) return;

        switch (nodo.tipo) {

            case "PROGRAMA":
            case "INSTRUCCIONES":
            case "BLOQUE":
                for (NodoAST hijo : nodo.hijos) {
                    recorrer(hijo);
                }
                break;

            case "DECLARACION":
                // Las declaraciones no generan instrucciones TAC.
                break;

            case "ASIGNACION":
                if (!nodo.hijos.isEmpty()) {
                    String resultado = generarExpresion(nodo.hijos.get(0));
                    codigo.add(nodo.valor + " = " + resultado);
                }
                break;

            case "IF":
                generarIf(nodo);
                break;

            case "IF_ELSE":
                generarIfElse(nodo);
                break;
        }
    }

    private String generarExpresion(NodoAST nodo) {
        if (nodo == null) return "";

        if (nodo.tipo.equals("NUMERO")
                || nodo.tipo.equals("IDENTIFICADOR")) {
            return nodo.valor;
        }

        if (nodo.tipo.equals("OPERACION")
                && nodo.hijos.size() == 2) {

            String izquierda = generarExpresion(nodo.hijos.get(0));
            String derecha = generarExpresion(nodo.hijos.get(1));

            String temporal = nuevoTemporal();

            codigo.add(temporal + " = " + izquierda
                    + " " + nodo.valor + " " + derecha);

            return temporal;
        }

        return nodo.valor;
    }

    private void generarIf(NodoAST nodo) {
        if (nodo.hijos.size() < 2) return;

        String etiquetaFin = nuevaEtiqueta();

        generarCondicion(nodo.hijos.get(0), etiquetaFin);
        recorrer(nodo.hijos.get(1));

        codigo.add(etiquetaFin + ":");
    }

    private void generarIfElse(NodoAST nodo) {
        if (nodo.hijos.size() < 3) return;

        String etiquetaElse = nuevaEtiqueta();
        String etiquetaFin = nuevaEtiqueta();

        generarCondicion(nodo.hijos.get(0), etiquetaElse);
        recorrer(nodo.hijos.get(1));

        codigo.add("goto " + etiquetaFin);
        codigo.add(etiquetaElse + ":");

        recorrer(nodo.hijos.get(2));

        codigo.add(etiquetaFin + ":");
    }

    private void generarCondicion(NodoAST condicion,
                                  String etiquetaFalsa) {

        if (condicion == null
                || condicion.hijos.size() != 2) return;

        String izquierda = generarExpresion(condicion.hijos.get(0));
        String derecha = generarExpresion(condicion.hijos.get(1));

        codigo.add("ifFalse " + izquierda + " "
                + condicion.valor + " " + derecha
                + " goto " + etiquetaFalsa);
    }

    private String nuevoTemporal() {
        contadorTemporales++;
        return "t" + contadorTemporales;
    }

    private String nuevaEtiqueta() {
        contadorEtiquetas++;
        return "L" + contadorEtiquetas;
    }
}
