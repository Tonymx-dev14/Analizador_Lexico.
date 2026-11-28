
%%
%class Lexer
%unicode
%cup
%line
%column

LETRA   = [a-zA-Z_]
DIGITO  = [0-9]
ID      = {LETRA}({LETRA}|{DIGITO})*
VAL_DEC = {DIGITO}+"."{DIGITO}+
VAL_NUM = {DIGITO}+
ESPACIO = [ \t\r\n]+

%%

/* PALABRAS RESERVADAS */

"IF"    { return new java_cup.runtime.Symbol(sym.IF, yyline+1, yycolumn+1, yytext()); }
"ELSE"  { return new java_cup.runtime.Symbol(sym.ELSE, yyline+1, yycolumn+1, yytext()); }
"NUM"   { return new java_cup.runtime.Symbol(sym.NUM, yyline+1, yycolumn+1, yytext()); }
"DEC"   { return new java_cup.runtime.Symbol(sym.DEC, yyline+1, yycolumn+1, yytext()); }

/* IDENTIFICADORES Y NUMEROS */

{ID}      { return new java_cup.runtime.Symbol(sym.ID, yyline+1, yycolumn+1, yytext()); }
{VAL_DEC} { return new java_cup.runtime.Symbol(sym.VAL_DEC, yyline+1, yycolumn+1, Double.parseDouble(yytext())); }
{VAL_NUM} { return new java_cup.runtime.Symbol(sym.VAL_NUM, yyline+1, yycolumn+1, Integer.parseInt(yytext())); }

/* OPERADORES RELACIONALES */

">=" { return new java_cup.runtime.Symbol(sym.GE, yyline+1, yycolumn+1, yytext()); }
"<=" { return new java_cup.runtime.Symbol(sym.LE, yyline+1, yycolumn+1, yytext()); }
"==" { return new java_cup.runtime.Symbol(sym.EQ, yyline+1, yycolumn+1, yytext()); }
"!=" { return new java_cup.runtime.Symbol(sym.NE, yyline+1, yycolumn+1, yytext()); }
">"  { return new java_cup.runtime.Symbol(sym.GT, yyline+1, yycolumn+1, yytext()); }
"<"  { return new java_cup.runtime.Symbol(sym.LT, yyline+1, yycolumn+1, yytext()); }

/* OPERADORES ARITMETICOS */

"+" { return new java_cup.runtime.Symbol(sym.PLUS, yyline+1, yycolumn+1, yytext()); }
"-" { return new java_cup.runtime.Symbol(sym.MINUS, yyline+1, yycolumn+1, yytext()); }
"*" { return new java_cup.runtime.Symbol(sym.TIMES, yyline+1, yycolumn+1, yytext()); }
"/" { return new java_cup.runtime.Symbol(sym.DIVIDE, yyline+1, yycolumn+1, yytext()); }

/* ASIGNACION Y DELIMITADORES */

"=" { return new java_cup.runtime.Symbol(sym.ASSIGN, yyline+1, yycolumn+1, yytext()); }
";" { return new java_cup.runtime.Symbol(sym.SEMI, yyline+1, yycolumn+1, yytext()); }

"(" { return new java_cup.runtime.Symbol(sym.LPAREN, yyline+1, yycolumn+1, yytext()); }
")" { return new java_cup.runtime.Symbol(sym.RPAREN, yyline+1, yycolumn+1, yytext()); }
"{" { return new java_cup.runtime.Symbol(sym.LBRACE, yyline+1, yycolumn+1, yytext()); }
"}" { return new java_cup.runtime.Symbol(sym.RBRACE, yyline+1, yycolumn+1, yytext()); }

/* ESPACIOS */

{ESPACIO} { /* Ignorar espacios */ }

/* ERRORES LEXICOS */

[^] {
    System.err.println("Error léxico: carácter '" + yytext() +
        "' en línea " + (yyline+1) +
        ", columna " + (yycolumn+1));

    return new java_cup.runtime.Symbol(
        sym.ERROR, yyline+1, yycolumn+1, yytext()
    );
}
