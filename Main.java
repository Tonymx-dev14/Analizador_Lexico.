
import java.io.*;

public class Main {

    public static void main(String[] args) {

        try {

            String archivo = (args.length > 0) ? args[0] : "entrada.txt";

            parser.inicializar();

            System.out.println("===== ANALISIS LEXICO =====");

            Lexer lexer = new Lexer(new FileReader(archivo));

            java_cup.runtime.Symbol token;

            while ((token = lexer.next_token()).sym != sym.EOF) {

                System.out.println(
                    "Token: " + sym.terminalNames[token.sym] +
                    " | Valor: " + token.value
                );
            }

            System.out.println("\n===== ANALISIS SINTACTICO Y SEMANTICO =====");

            Lexer lexerSintactico = new Lexer(new FileReader(archivo));

            parser sintactico = new parser(lexerSintactico);

            sintactico.parse();

            if (parser.erroresSemanticos.isEmpty()) {

                System.out.println("\nAnalisis semantico correcto.");

            } else {

                System.out.println("\nERRORES SEMANTICOS:");

                for (String error : parser.erroresSemanticos) {
                    System.out.println("- " + error);
                }
            }

            System.out.println("\n===== TABLA DE SIMBOLOS =====");

            for (String nombre : parser.tablaSimbolos.keySet()) {
                System.out.println(
                    nombre + " -> " + parser.tablaSimbolos.get(nombre)
                );
            }

        } catch (Exception e) {

            System.out.println("Error durante el analisis: " + e.getMessage());

        }
    }
}
