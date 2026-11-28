
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.tree.DefaultMutableTreeNode;
import java.awt.*;
import java.io.StringReader;
import java.util.List;

public class Interfaz extends JFrame {

    private JTextArea codigo;
    private JTextArea areaTAC;
    private JTextArea areaOptimizacion;
    private JTree arbolAST;

    private JTable tablaLexica;
    private JTable tablaSintactica;
    private JTable tablaSemantica;
    private JTable tablaSimbolos;

    private JLabel estadoLexico;
    private JLabel estadoSintactico;
    private JLabel estadoSemantico;

    private DefaultTableModel modeloLexico;
    private DefaultTableModel modeloSintactico;
    private DefaultTableModel modeloSemantico;
    private DefaultTableModel modeloSimbolos;

    public Interfaz() {

        setTitle("Compilador - Analizador Léxico, Sintáctico y Semántico");
        setSize(1250, 800);
        setMinimumSize(new Dimension(950, 650));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel principal = new JPanel(new BorderLayout(10, 10));
        principal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titulo = new JLabel("COMPILADOR");
        titulo.setFont(new Font("Arial", Font.BOLD, 26));

        JLabel subtitulo = new JLabel(
            "Análisis Léxico, Sintáctico, Semántico y Optimización"
        );

        JPanel encabezado = new JPanel(new GridLayout(2, 1));
        encabezado.add(titulo);
        encabezado.add(subtitulo);

        codigo = new JTextArea();
        codigo.setFont(new Font("Consolas", Font.PLAIN, 15));
        codigo.setText(
            "NUM edad;\n" +
            "DEC promedio;\n\n" +
            "edad = 20;\n" +
            "promedio = 9.5;\n\n" +
            "IF (edad >= 18) {\n" +
            "    edad = edad + 5;\n" +
            "}"
        );

        JPanel panelCodigo = new JPanel(new BorderLayout(5, 5));
        panelCodigo.add(new JScrollPane(codigo), BorderLayout.CENTER);

        JButton btnAnalizar = new JButton("Analizar código");
        JButton btnLimpiar = new JButton("Limpiar");

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        botones.add(btnLimpiar);
        botones.add(btnAnalizar);

        panelCodigo.add(botones, BorderLayout.SOUTH);

        modeloLexico = crearModelo(
            "Lexema", "Token", "Categoría", "Línea", "Columna"
        );

        modeloSintactico = crearModelo(
            "N.º", "Regla gramatical aplicada"
        );

        modeloSemantico = crearModelo(
            "Regla semántica", "Expresión", "Resultado", "Observación"
        );

        modeloSimbolos = crearModelo(
            "Identificador", "Tipo", "Ámbito"
        );

        tablaLexica = crearTabla(modeloLexico);
        tablaSintactica = crearTabla(modeloSintactico);
        tablaSemantica = crearTabla(modeloSemantico);
        tablaSimbolos = crearTabla(modeloSimbolos);

        areaTAC = crearAreaTexto();
        areaOptimizacion = crearAreaTexto();

        arbolAST = new JTree(
            new DefaultMutableTreeNode("AST - Sin analizar")
        );

        JTabbedPane pestañas = new JTabbedPane();

        pestañas.addTab("Código fuente", panelCodigo);
        pestañas.addTab("Análisis léxico", crearPanelTabla(tablaLexica));
        pestañas.addTab("Análisis sintáctico", crearPanelTabla(tablaSintactica));
        pestañas.addTab("Análisis semántico", crearPanelTabla(tablaSemantica));
        pestañas.addTab("Tabla de símbolos", crearPanelTabla(tablaSimbolos));
        pestañas.addTab("Árbol AST", new JScrollPane(arbolAST));
        pestañas.addTab("Código de tres direcciones",
            new JScrollPane(areaTAC));
        pestañas.addTab("Optimización",
            new JScrollPane(areaOptimizacion));

        estadoLexico = new JLabel("Léxico: pendiente");
        estadoSintactico = new JLabel("Sintáctico: pendiente");
        estadoSemantico = new JLabel("Semántico: pendiente");

        JPanel estados = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 5));
        estados.add(estadoLexico);
        estados.add(estadoSintactico);
        estados.add(estadoSemantico);

        principal.add(encabezado, BorderLayout.NORTH);
        principal.add(pestañas, BorderLayout.CENTER);
        principal.add(estados, BorderLayout.SOUTH);

        add(principal);

        btnAnalizar.addActionListener(e -> analizarCodigo());
        btnLimpiar.addActionListener(e -> limpiar());
    }

    private JTextArea crearAreaTexto() {

        JTextArea area = new JTextArea();
        area.setFont(new Font("Consolas", Font.PLAIN, 15));
        area.setEditable(false);
        area.setMargin(new Insets(10, 10, 10, 10));

        return area;
    }

    private DefaultTableModel crearModelo(String... columnas) {

        return new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
    }

    private JTable crearTabla(DefaultTableModel modelo) {

        JTable tabla = new JTable(modelo);
        tabla.setFont(new Font("Arial", Font.PLAIN, 13));
        tabla.setRowHeight(25);
        tabla.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        return tabla;
    }

    private JPanel crearPanelTabla(JTable tabla) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);

        return panel;
    }

    private String obtenerCategoria(int token) {

        switch (token) {

            case 0:
                return "Desconocido";

            case sym.IF:
            case sym.ELSE:
            case sym.NUM:
            case sym.DEC:
                return "Palabra reservada";

            case sym.ID:
                return "Identificador";

            case sym.VAL_NUM:
                return "Número entero";

            case sym.VAL_DEC:
                return "Número decimal";

            case sym.GE:
            case sym.LE:
            case sym.EQ:
            case sym.NE:
            case sym.GT:
            case sym.LT:
                return "Operador relacional";

            case sym.PLUS:
            case sym.MINUS:
            case sym.TIMES:
            case sym.DIVIDE:
                return "Operador aritmético";

            case sym.ASSIGN:
                return "Operador de asignación";

            case sym.SEMI:
            case sym.LPAREN:
            case sym.RPAREN:
            case sym.LBRACE:
            case sym.RBRACE:
                return "Delimitador";

            case sym.ERROR:
                return "Error léxico";

            default:
                return "Otro";
        }
    }

    private void analizarCodigo() {

        limpiarTablas();

        String fuente = codigo.getText();

        parser.inicializar();

        boolean errorLexico = false;

        try {

            // ANALISIS LEXICO

            Lexer lexer = new Lexer(new StringReader(fuente));
            java_cup.runtime.Symbol token;

            while ((token = lexer.next_token()).sym != sym.EOF) {

                String lexema = token.value != null
                    ? token.value.toString()
                    : "";

                String nombreToken = sym.terminalNames[token.sym];

                modeloLexico.addRow(new Object[]{
                    lexema,
                    nombreToken,
                    obtenerCategoria(token.sym),
                    token.left,
                    token.right
                });

                if (token.sym == sym.ERROR) {
                    errorLexico = true;
                }
            }

            if (errorLexico) {

                estadoLexico.setText("Léxico: ERROR");
                estadoSintactico.setText("Sintáctico: no ejecutado");
                estadoSemantico.setText("Semántico: no ejecutado");

                return;
            }

            estadoLexico.setText("Léxico: CORRECTO");

            // ANALISIS SINTACTICO Y SEMANTICO

            Lexer lexerSintactico = new Lexer(new StringReader(fuente));
            parser sintactico = new parser(lexerSintactico);

            sintactico.parse();

            estadoSintactico.setText("Sintáctico: CORRECTO");

            for (int i = 0; i < parser.reglasSintacticas.size(); i++) {

                modeloSintactico.addRow(new Object[]{
                    i + 1,
                    parser.reglasSintacticas.get(i)
                });
            }

            // RESULTADOS SEMANTICOS

            for (String[] resultado : parser.resultadosSemanticos) {

                modeloSemantico.addRow(new Object[]{
                    resultado[0],
                    resultado[1],
                    resultado[2],
                    resultado[3]
                });
            }

            if (parser.erroresSemanticos.isEmpty()) {
                estadoSemantico.setText("Semántico: CORRECTO");
            } else {
                estadoSemantico.setText("Semántico: ERROR");
            }

            // TABLA DE SIMBOLOS

            for (String nombre : parser.tablaSimbolos.keySet()) {

                modeloSimbolos.addRow(new Object[]{
                    nombre,
                    parser.tablaSimbolos.get(nombre),
                    "Global"
                });
            }

            // GENERACION DEL AST

            NodoAST raiz = parser.raizAST;

            if (raiz != null) {

                DefaultMutableTreeNode raizVisual =
                    construirArbolVisual(raiz);

                arbolAST.setModel(
                    new javax.swing.tree.DefaultTreeModel(raizVisual)
                );

            }

            // GENERACION DE CODIGO DE TRES DIRECCIONES

            if (raiz != null && parser.erroresSemanticos.isEmpty()) {

                GeneradorTAC generador = new GeneradorTAC();

                List<String> codigoTAC = generador.generar(raiz);

                areaTAC.setText("");

                for (String linea : codigoTAC) {
                    areaTAC.append(linea + "\n");
                }

                // OPTIMIZACION

                Optimizador optimizador = new Optimizador();

                List<String> codigoOptimizado =
                    optimizador.optimizar(codigoTAC);

                areaOptimizacion.setText(
                    "========== CÓDIGO ORIGINAL ==========\n\n"
                );

                for (String linea : codigoTAC) {
                    areaOptimizacion.append(linea + "\n");
                }

                areaOptimizacion.append(
                    "\n========== CÓDIGO OPTIMIZADO ==========\n\n"
                );

                for (String linea : codigoOptimizado) {
                    areaOptimizacion.append(linea + "\n");
                }

            } else {

                areaTAC.setText(
                    "No se generó código debido a errores semánticos."
                );

                areaOptimizacion.setText(
                    "No se realizó la optimización."
                );
            }

            JOptionPane.showMessageDialog(
                this,
                "Análisis y generación de código finalizados.",
                "Compilador",
                JOptionPane.INFORMATION_MESSAGE
            );

        } catch (Exception e) {

            estadoSintactico.setText("Sintáctico: ERROR");

            JOptionPane.showMessageDialog(
                this,
                "Error durante el análisis:\n" + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private DefaultMutableTreeNode construirArbolVisual(NodoAST nodo) {

        DefaultMutableTreeNode visual =
            new DefaultMutableTreeNode(nodo.toString());

        for (NodoAST hijo : nodo.hijos) {
            visual.add(construirArbolVisual(hijo));
        }

        return visual;
    }

    private void limpiarTablas() {

        modeloLexico.setRowCount(0);
        modeloSintactico.setRowCount(0);
        modeloSemantico.setRowCount(0);
        modeloSimbolos.setRowCount(0);

        estadoLexico.setText("Léxico: pendiente");
        estadoSintactico.setText("Sintáctico: pendiente");
        estadoSemantico.setText("Semántico: pendiente");

        areaTAC.setText("");
        areaOptimizacion.setText("");

        arbolAST.setModel(
            new javax.swing.tree.DefaultTreeModel(
                new DefaultMutableTreeNode("AST - Sin analizar")
            )
        );
    }

    private void limpiar() {

        codigo.setText("");
        limpiarTablas();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            Interfaz ventana = new Interfaz();
            ventana.setVisible(true);
        });
    }
}
