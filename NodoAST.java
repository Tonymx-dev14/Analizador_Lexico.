
import java.util.ArrayList;
import java.util.List;

public class NodoAST {

    public String tipo;
    public String valor;
    public String tipoDato;

    public List<NodoAST> hijos;

    public NodoAST(String tipo, String valor) {

        this.tipo = tipo;
        this.valor = valor;
        this.tipoDato = "";
        this.hijos = new ArrayList<>();
    }

    public NodoAST(String tipo, String valor, String tipoDato) {

        this.tipo = tipo;
        this.valor = valor;
        this.tipoDato = tipoDato;
        this.hijos = new ArrayList<>();
    }

    public void agregarHijo(NodoAST hijo) {

        if (hijo != null) {
            hijos.add(hijo);
        }
    }

    public String toString() {

        if (valor == null || valor.isEmpty()) {
            return tipo;
        }

        return tipo + ": " + valor;
    }
}

