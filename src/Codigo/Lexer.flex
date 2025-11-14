package Codigo;
import static Codigo.Tokens.*;

%%
%class Lexer
%type Tokens
%unicode
%line
%column

L = [a-zA-Z_]
D = [0-9]
espacio = [ \t\r\n]+
comentarioML = "/*"([^*]|(\*+[^*/]))*"*/"   // NUEVO

%{
    public String lexeme;
%}

%%
//palabras reservadas
"int"      { lexeme=yytext(); return Reservadas; }
"if"       { lexeme=yytext(); return Reservadas; }
"else"     { lexeme=yytext(); return Reservadas; }
"float"    { lexeme=yytext(); return Reservadas; }
"char"     { lexeme=yytext(); return Reservadas; }
"main"     { lexeme=yytext(); return Reservadas; }
"while"    { lexeme=yytext(); return Reservadas; }
"return"   { lexeme=yytext(); return Reservadas; }
"for"      { lexeme=yytext(); return Reservadas; }
"boolean"  { lexeme=yytext(); return Reservadas; }
"true"     { lexeme=yytext(); return Reservadas; }
"false"    { lexeme=yytext(); return Reservadas; }


{espacio}          { /* ignore */ }
"//".*             { /* ignore */ }
{comentarioML}     { /* ignore */ }


// operadores
"="        { return Igual; }
"=="       { return IgualIgual; }
"!="       { return Diferente; }
">"        { return Mayor; }
"<"        { return Menor; }
">="       { return MayorIgual; }
"<="       { return MenorIgual; }

"+"        { return Suma; }
"-"        { return Resta; }
"*"        { return Multiplicacion; }
"/"        { return Division; }

//simbolos
";" { lexeme=yytext(); return OperadorLog; }
"(" { lexeme=yytext(); return OperadoreLog; }
")" { lexeme=yytext(); return OperadorLog; }
"{" { lexeme=yytext(); return OperadorLog; }
"}" { lexeme=yytext(); return OperadorLog; }
"," { lexeme=yytext(); return OperadorLog; }
"[" { lexeme=yytext(); return OperadorLog; }
"]" { lexeme=yytext(); return OperadorLog; }

// char
"\'"(.)"\'"        { lexeme=yytext(); return Caracter; }

// string
\"([^\"\\]|\\.)*\" { lexeme=yytext(); return Cadena; }

// identificadores
{L}({L}|{D})*  { lexeme=yytext(); return Identificador; }

{D}+("."{D}+)?
    { lexeme=yytext(); return Numero; }

. { return ERROR; }
