package Codigo;
import static Codigo.Tokens.*;
%%
%class Lexer
%type Tokens
L=[a-zA-Z_]+
D=[0-9]+
espacio=[ ,\t,\r,\n]+
%{
    public String lexeme;
%}
%%
int |
if |
else |
float |
char |
main |
While {lexeme=yytext(); return Reservadas;}

{espacio} {/*Ignore*/}
"//".* {/*Ignore*/}
"=" {return Igual;}
"+" {return Suma;}
"-" {return Resta;}
"*" {return Multiplicacion;}
"/" {return Division;}

";" {lexeme=yytext(); return OperadorLog;}
"(" {lexeme=yytext(); return OperadorLog;}
")" {lexeme=yytext(); return OperadorLog;}
"{" {lexeme=yytext(); return OperadorLog;}
"}" {lexeme=yytext(); return OperadorLog;}
"'" {lexeme=yytext(); return OperadorLog;}

[0-9]{8} {lexeme=yytext(); return NumeroControl;}
[0-9]{10} {lexeme=yytext(); return NumeroTelefono;}

{L}({L}|{D})* {lexeme=yytext(); return Identificador;}
("(-"{D}+")")|{D}+ {lexeme=yytext(); return Numero;}
. {return ERROR;}

/*
FALTAN
  Palabras clave
    "public",
    "class",
    "static",
    "void",
    "String",
    "double",
    "boolean",
    "return",
    "for"

  Operadores
    "%",
    "<",
    ">",
    "&&",
    "|",
    "!"

  Separadores
    "[",
    "]",
    "."


CP
89400
89450
55719
89[0-9]{3}

CONTRASEÑA
R7Xm5. (6,12)
H9J20#
[A-Z|a-z|0-9]{5,11}[\.!#]

CORREO
cloud87mago@gmail.com
tareas12@gmail.com
diegomoreeno@hotmail.com

l22070024@cdmadero.tecnm.mx
l21070581@cdmadero.tecnm.mx



main()
{
int a,b,c=7;
float r=2.3;
char z='h';
for(a<b)
}

usar regex para numeero de cotrol

analizar: ejemplo numero control analizar 22070024

(22) año que entramos
(07) mes
(0) numeero deel tec
(024) numeero aleatorio

*/