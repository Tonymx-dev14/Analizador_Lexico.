# Analizador Léxico, Sintáctico y Semántico

Compilador desarrollado en Java como proyecto académico para la asignatura **Lenguajes y Autómatas II** de Ingeniería en Sistemas Computacionales.

El proyecto implementa las principales etapas de un compilador, desde el análisis del código fuente hasta la generación y optimización de código intermedio.

## Características principales

- **Análisis léxico:** identificación y clasificación de tokens mediante JFlex.
- **Análisis sintáctico:** validación de la estructura del código fuente mediante Java CUP.
- **Análisis semántico:** identificación de variables, comprobación de tipos y validación de asignaciones.
- **Tabla de símbolos:** registro de identificadores y sus tipos de datos.
- **Árbol de sintaxis abstracta (AST):** representación jerárquica de la estructura del programa.
- **Generación de código de tres direcciones (TAC):** transformación de instrucciones en código intermedio.
- **Optimización de código:** propagación y plegado de constantes, simplificación algebraica y optimización de mirilla.
- **Interfaz gráfica:** entorno visual desarrollado con Java Swing para ingresar código y consultar los resultados de cada etapa.

## Tecnologías utilizadas

| Tecnología | Aplicación |
|---|---|
| Java | Lenguaje de programación principal |
| JFlex 1.9.1 | Generación del analizador léxico |
| Java CUP | Generación del analizador sintáctico |
| Java Swing | Desarrollo de la interfaz gráfica |
| Visual Studio Code | Entorno de desarrollo |

## Estructura del proyecto

```text
Analizador_Lexico/
│
├── lib/
│   ├── java-cup.jar
│   └── java-cup-runtime.jar
│
├── Lexer.flex
├── Lexer.java
├── AnalizadorSintactico.cup
├── parser.java
├── sym.java
├── NodoAST.java
├── GeneradorTAC.java
├── Optimizador.java
├── Interfaz.java
├── Main.java
├── entrada.txt
├── jflex-full-1.9.1.jar
└── .gitignore
```

## Requisitos

- JDK de Java instalado.
- Visual Studio Code (opcional).
- Bibliotecas JFlex y Java CUP incluidas en el proyecto.

## Instalación y ejecución

Clonar el repositorio:

```bash
git clone https://github.com/Tonymx-dev14/Analizador_Lexico..git
```

Entrar en la carpeta del proyecto:

```bash
cd Analizador_Lexico.
```

### Compilar el proyecto

Desde PowerShell, ejecutar:

```powershell
javac -cp ".;lib\java-cup.jar;lib\java-cup-runtime.jar" *.java
```

### Ejecutar la interfaz gráfica

```powershell
java -cp ".;lib\java-cup.jar;lib\java-cup-runtime.jar" Interfaz
```

## Ejemplo de código fuente

```java
NUM a;
NUM b;
NUM resultado;

a = 10;
b = 5;

resultado = a + b * 2;

IF (resultado > 15) {
    resultado = resultado + 0;
}
```

El compilador procesa el código y permite visualizar los resultados del análisis léxico, sintáctico y semántico, así como el árbol AST, el código de tres direcciones y su versión optimizada.

## Autor

**Antonio Aguilar M**

Ingeniería en Sistemas Computacionales

Proyecto académico — Lenguajes y Autómatas II.

---

Desarrollado como parte del aprendizaje de los fundamentos del diseño y construcción de compiladores.